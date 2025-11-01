package com.mapbox.mapboxsdk.style.types;

import com.mapbox.mapboxsdk.utils.ColorUtils;
import java.util.Arrays;
import java.util.HashMap;
import p000X.AbstractC44814L6t;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC56223RyW;
import p000X.AnonymousClass001;
import p000X.C18P;

/* loaded from: classes10.dex */
public class FormattedSection {
    public Number fontScale;
    public String[] fontStack;
    public String text;
    public String textColor;

    public FormattedSection(String str) {
        this(str, null, null, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                FormattedSection formattedSection = (FormattedSection) obj;
                String str = this.text;
                String str2 = formattedSection.text;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                Number number = this.fontScale;
                Number number2 = formattedSection.fontScale;
                if (number != null) {
                    if (!number.equals(number2)) {
                        return false;
                    }
                } else if (number2 != null) {
                    return false;
                }
                if (Arrays.equals(this.fontStack, formattedSection.fontStack)) {
                    String str3 = this.textColor;
                    String str4 = formattedSection.textColor;
                    if (str3 != null) {
                        return str3.equals(str4);
                    }
                    if (str4 == null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public Number getFontScale() {
        return this.fontScale;
    }

    public String[] getFontStack() {
        return this.fontStack;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        return (((((C18P.A06(this.text) * 31) + AnonymousClass001.A03(this.fontScale)) * 31) + Arrays.hashCode(this.fontStack)) * 31) + AbstractC50863Ofy.A0E(this.textColor);
    }

    public void setFontScale(Number number) {
        this.fontScale = number;
    }

    public void setFontStack(String[] strArr) {
        this.fontStack = strArr;
    }

    public void setTextColor(int i) {
        this.textColor = ColorUtils.colorToRgbaString(i);
    }

    public Object[] toArray() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("font-scale", this.fontScale);
        mapA0w.put("text-font", this.fontStack);
        mapA0w.put("text-color", this.textColor);
        return new Object[]{this.text, mapA0w};
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FormattedSection{text='");
        char cA00 = AbstractC44814L6t.A00(this.text, sbA0k);
        sbA0k.append(AbstractC56223RyW.A00(48));
        sbA0k.append(this.fontScale);
        sbA0k.append(", fontStack=");
        sbA0k.append(Arrays.toString(this.fontStack));
        sbA0k.append(", textColor='");
        sbA0k.append(this.textColor);
        sbA0k.append(cA00);
        return AnonymousClass001.A0f(sbA0k);
    }

    @Deprecated
    public FormattedSection(String str, Number number, String[] strArr) {
        this(str, number, strArr, null);
    }

    public void setTextColor(Object obj) {
        this.textColor = (String) obj;
    }

    @Deprecated
    public FormattedSection(String str, String[] strArr) {
        this(str, null, strArr, null);
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    @Deprecated
    public FormattedSection(String str, Number number) {
        this(str, number, null, null);
    }

    public FormattedSection(String str, Number number, String[] strArr, String str2) {
        this.text = str;
        this.fontScale = number;
        this.fontStack = strArr;
        this.textColor = str2;
    }
}
