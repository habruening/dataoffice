<?xml version="1.0" encoding="UTF-8"?>

<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:fo="http://www.w3.org/1999/XSL/Format">

  <xsl:output method="xml" indent="yes" encoding="UTF-8" />

  <xsl:template match="@* | node()">
    <xsl:copy>
      <xsl:apply-templates select="@* | node()"/>
    </xsl:copy>
  </xsl:template>

  <xsl:template match="mathml">
    <fo:instream-foreign-object>
      <math xmlns="http://www.w3.org/1998/Math/MathML">
        <xsl:apply-templates select="node()">
        </xsl:apply-templates>
      </math>
    </fo:instream-foreign-object>
  </xsl:template>

  <xsl:template match="/">
    <fo:root>
      <fo:layout-master-set>
        <fo:simple-page-master master-name="A4" page-width="21cm" page-height="29.7cm" margin-top="2cm" margin-bottom="2cm" margin-left="2.5cm" margin-right="2cm">
          <fo:region-body margin-top="3cm" margin-bottom="1cm" />
        </fo:simple-page-master>
      </fo:layout-master-set>

      <fo:page-sequence master-reference="A4">
        <fo:flow flow-name="xsl-region-body">
          <fo:block font-family="Arial" font-size="11pt" space-after="2cm">
            <xsl:for-each select="letter/recipient/line">
              <fo:block>
                <xsl:value-of select="." />
              </fo:block>
            </xsl:for-each>
          </fo:block>

          <fo:block font-family="Arial" font-size="11pt" font-weight="bold" space-after="1cm">
            <xsl:value-of select="letter/subject" />
          </fo:block>

          <fo:block font-family="Arial" font-size="11pt" space-after="0.5cm">
            <xsl:value-of select="letter/salutation" />
          </fo:block>

          <fo:block font-family="Arial" font-size="11pt" line-height="1.4" text-align="justify" space-after="0.5cm">
            <xsl:for-each select="letter/content/para">
              <fo:block space-after="0.5cm">
                <xsl:apply-templates select="node()"/>
              </fo:block>
            </xsl:for-each>
          </fo:block>

          <fo:block font-family="Arial" font-size="11pt" space-before="1cm">
            <xsl:value-of select="letter/signature" />
          </fo:block>
        </fo:flow>
      </fo:page-sequence>
    </fo:root>
  </xsl:template>
</xsl:stylesheet>