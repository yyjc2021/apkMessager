package p000X;

import android.text.Layout;
import android.text.TextUtils;
import com.facebook.common.dextricks.Constants;
import java.text.Bidi;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TF3 {
    public Layout A00;
    public List A01;
    public List A02;
    public char[] A03;
    public boolean[] A04;

    public static final int A00(TF3 tf3, int i, int i2) {
        while (i > i2) {
            char cCharAt = tf3.A00.getText().charAt(i - 1);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\u1680') {
                if (C24750yX.A00(cCharAt, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) < 0 || C24750yX.A00(cCharAt, 8202) > 0) {
                    if (cCharAt != '\u205f' && cCharAt != '\u3000') {
                        break;
                    }
                } else if (cCharAt == '\u2007') {
                    break;
                }
            }
            i--;
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x01f6, code lost:
    
        if (r20 == false) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0208, code lost:
    
        if (r20 == false) goto L143;
     */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float A01(int i, boolean z, boolean z2) {
        int lineForOffset;
        Bidi bidi;
        Bidi bidiCreateLineBidi;
        int i2;
        int i3;
        int i4;
        int iA00 = i;
        if (z2) {
            Layout layout = this.A00;
            if (i <= 0) {
                lineForOffset = 0;
            } else if (iA00 >= AbstractC56225RyY.A0H(layout)) {
                lineForOffset = layout.getLineCount() - 1;
            } else {
                lineForOffset = layout.getLineForOffset(iA00);
                int lineStart = layout.getLineStart(lineForOffset);
                int lineEnd = layout.getLineEnd(lineForOffset);
                if ((lineStart == iA00 || lineEnd == iA00) && lineStart == iA00) {
                    lineForOffset--;
                }
            }
            int lineStart2 = layout.getLineStart(lineForOffset);
            int lineEnd2 = layout.getLineEnd(lineForOffset);
            if ((iA00 == lineStart2 || iA00 == lineEnd2) && i != 0 && iA00 != AbstractC56225RyY.A0H(layout)) {
                List list = this.A02;
                int iA1B = AbstractC16250gj.A1B(Integer.valueOf(iA00), list, list.size());
                int i5 = iA1B + 1;
                if (iA1B < 0) {
                    i5 = -i5;
                }
                if (i5 > 0) {
                    int i6 = i5 - 1;
                    if (iA00 == AbstractC93754aD.A06(list, i6)) {
                        i5 = i6;
                    }
                }
                Layout layout2 = this.A00;
                boolean zA1P = AnonymousClass001.A1P(layout2.getParagraphDirection(layout2.getLineForOffset(i5 == 0 ? 0 : AbstractC93754aD.A06(this.A02, i5 - 1))), -1);
                boolean z3 = zA1P;
                int iA002 = A00(this, lineEnd2, lineStart2);
                int iA06 = i5 == 0 ? 0 : AbstractC93754aD.A06(this.A02, i5 - 1);
                int i7 = lineStart2 - iA06;
                int i8 = iA002 - iA06;
                boolean[] zArr = this.A04;
                if (zArr[i5]) {
                    bidi = (Bidi) this.A01.get(i5);
                } else {
                    int iA062 = i5 == 0 ? 0 : AbstractC93754aD.A06(this.A02, i5 - 1);
                    int iA063 = AbstractC93754aD.A06(this.A02, i5);
                    int i9 = iA063 - iA062;
                    char[] cArr = this.A03;
                    if (cArr == null || cArr.length < i9) {
                        cArr = new char[i9];
                    }
                    char[] cArr2 = cArr;
                    TextUtils.getChars(this.A00.getText(), iA062, iA063, cArr, 0);
                    if (Bidi.requiresBidi(cArr, 0, i9)) {
                        Layout layout3 = this.A00;
                        bidi = new Bidi(cArr, 0, null, 0, i9, AnonymousClass001.A1P(layout3.getParagraphDirection(layout3.getLineForOffset(i5 == 0 ? 0 : AbstractC93754aD.A06(this.A02, i5 + (-1)))), -1) ? 1 : 0);
                        if (bidi.getRunCount() == 1) {
                            bidi = null;
                        }
                        this.A01.set(i5, bidi);
                        zArr[i5] = true;
                        if (bidi != null && cArr == (cArr2 = this.A03)) {
                            cArr2 = null;
                        }
                        this.A03 = cArr2;
                    }
                }
                if (bidi == null || (bidiCreateLineBidi = bidi.createLineBidi(i7, i8)) == null || bidiCreateLineBidi.getRunCount() == 1) {
                    boolean zIsRtlCharAt = layout.isRtlCharAt(lineStart2);
                    if (z || zA1P == zIsRtlCharAt) {
                        z3 = false;
                        if (!zA1P) {
                            z3 = true;
                        }
                    }
                    return iA00 != lineStart2 ? layout.getLineRight(lineForOffset) : layout.getLineRight(lineForOffset);
                }
                int runCount = bidiCreateLineBidi.getRunCount();
                Sl9[] sl9Arr = new Sl9[runCount];
                for (int i10 = 0; i10 < runCount; i10++) {
                    int runStart = bidiCreateLineBidi.getRunStart(i10) + lineStart2;
                    int runLimit = bidiCreateLineBidi.getRunLimit(i10) + lineStart2;
                    boolean zA1P2 = AnonymousClass001.A1P(bidiCreateLineBidi.getRunLevel(i10) % 2, 1);
                    Sl9 sl9 = new Sl9();
                    sl9.A01 = runStart;
                    sl9.A00 = runLimit;
                    sl9.A02 = zA1P2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    sl9Arr[i10] = sl9;
                }
                int runCount2 = bidiCreateLineBidi.getRunCount();
                byte[] bArr = new byte[runCount2];
                for (int i11 = 0; i11 < runCount2; i11++) {
                    bArr[i11] = (byte) bidiCreateLineBidi.getRunLevel(i11);
                }
                Bidi.reorderVisually(bArr, 0, sl9Arr, 0, runCount);
                int i12 = -1;
                if (iA00 == lineStart2) {
                    int i13 = 0;
                    while (true) {
                        if (i13 >= runCount) {
                            break;
                        }
                        if (sl9Arr[i13].A01 == iA00) {
                            i12 = i13;
                            break;
                        }
                        i13++;
                    }
                    Sl9 sl92 = sl9Arr[i12];
                    if (z || zA1P == sl92.A02) {
                        z3 = false;
                        if (!zA1P) {
                            z3 = true;
                        }
                    }
                    if (i12 != 0 || !z3) {
                        if (i12 != runCount - 1) {
                            i4 = i12 + 1;
                            if (z3) {
                            }
                            i3 = sl9Arr[i4].A01;
                            return layout.getPrimaryHorizontal(i3);
                        }
                        i4 = i12 - 1;
                        i3 = sl9Arr[i4].A01;
                        return layout.getPrimaryHorizontal(i3);
                    }
                    return layout.getLineLeft(lineForOffset);
                }
                if (iA00 > iA002) {
                    iA00 = A00(this, iA00, lineStart2);
                }
                int i14 = 0;
                while (true) {
                    if (i14 >= runCount) {
                        break;
                    }
                    if (sl9Arr[i14].A00 == iA00) {
                        i12 = i14;
                        break;
                    }
                    i14++;
                }
                Sl9 sl93 = sl9Arr[i12];
                if (!z && zA1P != sl93.A02) {
                    z3 = false;
                    if (!zA1P) {
                        z3 = true;
                    }
                }
                if (i12 != 0 || !z3) {
                    if (i12 != runCount - 1) {
                        i2 = i12 + 1;
                        if (z3) {
                        }
                        i3 = sl9Arr[i2].A00;
                        return layout.getPrimaryHorizontal(i3);
                    }
                    i2 = i12 - 1;
                    i3 = sl9Arr[i2].A00;
                    return layout.getPrimaryHorizontal(i3);
                }
                return layout.getLineLeft(lineForOffset);
            }
        }
        Layout layout4 = this.A00;
        int lineEnd3 = layout4.getLineEnd(layout4.getLineForOffset(iA00));
        if (iA00 > lineEnd3) {
            iA00 = lineEnd3;
        }
        return z ? layout4.getPrimaryHorizontal(iA00) : layout4.getSecondaryHorizontal(iA00);
    }
}
