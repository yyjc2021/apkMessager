package p000X;

import android.graphics.Matrix;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;

/* loaded from: classes9.dex */
public final class LJ5 extends ViewStructure {
    public int A01;
    public ViewStructure.HtmlInfo A03;
    public AutofillValue A04;
    public CharSequence A05;
    public String A06;
    public boolean A07;
    public CharSequence[] A08;
    public String[] A09;
    public int A00 = -1;
    public final List A0A = AnonymousClass001.A0t();
    public int A02 = 0;

    @Override // android.view.ViewStructure
    public int addChildCount(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            LJ5 lj5 = new LJ5();
            lj5.A06 = this.A06;
            this.A0A.add(lj5);
        }
        return this.A0A.size();
    }

    @Override // android.view.ViewStructure
    public void asyncCommit() {
    }

    @Override // android.view.ViewStructure
    public ViewStructure asyncNewChild(int i) {
        LJ5 lj5 = new LJ5();
        lj5.A06 = this.A06;
        return lj5;
    }

    @Override // android.view.ViewStructure
    public AutofillId getAutofillId() {
        return null;
    }

    @Override // android.view.ViewStructure
    public int getChildCount() {
        return this.A0A.size();
    }

    @Override // android.view.ViewStructure
    public Bundle getExtras() {
        return null;
    }

    @Override // android.view.ViewStructure
    public CharSequence getHint() {
        return this.A05;
    }

    @Override // android.view.ViewStructure
    public CharSequence getText() {
        return null;
    }

    @Override // android.view.ViewStructure
    public int getTextSelectionEnd() {
        return 0;
    }

    @Override // android.view.ViewStructure
    public int getTextSelectionStart() {
        return 0;
    }

    @Override // android.view.ViewStructure
    public boolean hasExtras() {
        return false;
    }

    @Override // android.view.ViewStructure
    public ViewStructure newChild(int i) {
        LJ5 lj5 = new LJ5();
        lj5.A06 = this.A06;
        this.A0A.add(i, lj5);
        return lj5;
    }

    @Override // android.view.ViewStructure
    public ViewStructure.HtmlInfo.Builder newHtmlInfoBuilder(String str) {
        return new LJ3();
    }

    @Override // android.view.ViewStructure
    public void setAccessibilityFocused(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setActivated(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setAlpha(float f) {
    }

    @Override // android.view.ViewStructure
    public void setAutofillHints(String[] strArr) {
        this.A09 = strArr;
    }

    @Override // android.view.ViewStructure
    public void setAutofillId(AutofillId autofillId) {
    }

    @Override // android.view.ViewStructure
    public void setAutofillOptions(CharSequence[] charSequenceArr) {
        this.A08 = charSequenceArr;
    }

    @Override // android.view.ViewStructure
    public void setAutofillType(int i) {
        this.A00 = i;
    }

    @Override // android.view.ViewStructure
    public void setAutofillValue(AutofillValue autofillValue) {
        this.A04 = autofillValue;
    }

    @Override // android.view.ViewStructure
    public void setCheckable(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setChecked(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setChildCount(int i) {
    }

    @Override // android.view.ViewStructure
    public void setClassName(String str) {
    }

    @Override // android.view.ViewStructure
    public void setClickable(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setContentDescription(CharSequence charSequence) {
    }

    @Override // android.view.ViewStructure
    public void setContextClickable(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setDataIsSensitive(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setDimens(int i, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // android.view.ViewStructure
    public void setElevation(float f) {
    }

    @Override // android.view.ViewStructure
    public void setEnabled(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setFocusable(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setFocused(boolean z) {
        this.A07 = z;
    }

    @Override // android.view.ViewStructure
    public void setHint(CharSequence charSequence) {
        this.A05 = charSequence;
    }

    @Override // android.view.ViewStructure
    public void setHtmlInfo(ViewStructure.HtmlInfo htmlInfo) {
        this.A03 = htmlInfo;
    }

    @Override // android.view.ViewStructure
    public void setId(int i, String str, String str2, String str3) {
    }

    @Override // android.view.ViewStructure
    public void setInputType(int i) {
    }

    @Override // android.view.ViewStructure
    public void setLocaleList(LocaleList localeList) {
    }

    @Override // android.view.ViewStructure
    public void setLongClickable(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setOpaque(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setSelected(boolean z) {
    }

    @Override // android.view.ViewStructure
    public void setText(CharSequence charSequence) {
    }

    @Override // android.view.ViewStructure
    public void setTextLines(int[] iArr, int[] iArr2) {
    }

    @Override // android.view.ViewStructure
    public void setTextStyle(float f, int i, int i2, int i3) {
    }

    @Override // android.view.ViewStructure
    public void setTransformation(Matrix matrix) {
    }

    @Override // android.view.ViewStructure
    public void setVisibility(int i) {
        this.A02 = i;
    }

    @Override // android.view.ViewStructure
    public void setWebDomain(String str) {
        this.A06 = str;
    }

    @Override // android.view.ViewStructure
    public void setAutofillId(AutofillId autofillId, int i) {
        this.A01 = i;
    }

    @Override // android.view.ViewStructure
    public void setText(CharSequence charSequence, int i, int i2) {
    }
}
