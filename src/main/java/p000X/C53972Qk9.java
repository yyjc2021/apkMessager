package p000X;

import android.text.Editable;
import android.text.Selection;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;

/* renamed from: X.Qk9, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53972Qk9 {
    public InterfaceC55506RjX A00;
    public InterfaceC55507RjY A01;
    public C52573Ppg A02;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(InterfaceC55783RpX interfaceC55783RpX, C53972Qk9 c53972Qk9, CharSequence charSequence, int i, int i2, int i3, boolean z) {
        int iCharCount;
        C53700QYb c53700QYb;
        C51404Osb c51404OsbA00;
        int iA02;
        C51404Osb c51404OsbA002;
        int iA022;
        int iCharCount2 = i;
        QN6 qn6 = c53972Qk9.A02.A01;
        int i4 = 0;
        QN6 qn62 = null;
        int i5 = 0;
        char c = 1;
        QN6 qn63 = qn6;
        int iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
        int i6 = 0;
        boolean zBQE = true;
        loop0: while (true) {
            iCharCount = iCharCount2;
            while (iCharCount2 < i2 && i6 < i3 && zBQE) {
                SparseArray sparseArray = qn63.A00;
                QN6 qn64 = sparseArray == null ? null : (QN6) sparseArray.get(iCodePointAt);
                char c2 = 2;
                if (c != 2) {
                    c = 2;
                    qn63 = qn64;
                    i4 = 1;
                    if (qn64 == null) {
                        c = 1;
                        qn63 = qn6;
                        i4 = 0;
                        c2 = 1;
                    }
                } else if (qn64 != null) {
                    qn63 = qn64;
                    i4++;
                } else if (iCodePointAt != 65038) {
                    if (iCodePointAt != 65039) {
                        C53700QYb c53700QYb2 = qn63.A01;
                        if (c53700QYb2 != null) {
                            c2 = 3;
                            if (i4 != 1 || (((iA022 = (c51404OsbA002 = C53700QYb.A00(c53700QYb2)).A02(6)) != 0 && c51404OsbA002.A04.get(iA022 + c51404OsbA002.A00) != 0) || i5 == 65039)) {
                                qn62 = qn63;
                                c = 1;
                                qn63 = qn6;
                                i4 = 0;
                            }
                        }
                    }
                }
                i5 = iCodePointAt;
                if (c2 == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    iCharCount2 = iCharCount;
                } else if (c2 == 2) {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                } else if (z || !c53972Qk9.A03(qn62.A01, charSequence, iCharCount, iCharCount2)) {
                    zBQE = interfaceC55783RpX.BQE(qn62.A01, charSequence, iCharCount, iCharCount2);
                    i6++;
                }
            }
            break loop0;
        }
        if (c == 2 && (c53700QYb = qn63.A01) != null && ((i4 > 1 || (((iA02 = (c51404OsbA00 = C53700QYb.A00(c53700QYb)).A02(6)) != 0 && c51404OsbA00.A04.get(iA02 + c51404OsbA00.A00) != 0) || i5 == 65039)) && i6 < i3 && zBQE && (z || !c53972Qk9.A03(qn63.A01, charSequence, iCharCount, iCharCount2)))) {
            interfaceC55783RpX.BQE(qn63.A01, charSequence, iCharCount, iCharCount2);
        }
        return interfaceC55783RpX.BAr();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(Editable editable, KeyEvent keyEvent, boolean z) {
        AbstractC51369Orp[] abstractC51369OrpArr;
        int length;
        if (!(!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()))) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (abstractC51369OrpArr = (AbstractC51369Orp[]) editable.getSpans(selectionStart, selectionEnd, AbstractC51369Orp.class)) != null && (length = abstractC51369OrpArr.length) > 0) {
                int i = 0;
                do {
                    AbstractC51369Orp abstractC51369Orp = abstractC51369OrpArr[i];
                    int spanStart = editable.getSpanStart(abstractC51369Orp);
                    int spanEnd = editable.getSpanEnd(abstractC51369Orp);
                    if (!z) {
                        if (spanEnd != selectionStart) {
                        }
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                    if (spanStart != selectionStart) {
                        if (selectionStart <= spanStart || selectionStart >= spanEnd) {
                            i++;
                        }
                    }
                    editable.delete(spanStart, spanEnd);
                    return true;
                } while (i < length);
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004f, code lost:
    
        if (java.lang.Character.isLowSurrogate(r1) == false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0081, code lost:
    
        if (java.lang.Character.isHighSurrogate(r1) == false) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035 A[EDGE_INSN: B:77:0x0035->B:20:0x0035 BREAK  A[LOOP:3: B:24:0x003b->B:35:0x0051], EDGE_INSN: B:78:0x0035->B:20:0x0035 BREAK  A[LOOP:3: B:24:0x003b->B:35:0x0051, LOOP_LABEL: LOOP:3: B:24:0x003b->B:35:0x0051]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0038 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(Editable editable, InputConnection inputConnection, int i, int i2, boolean z) {
        int length;
        if (editable != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd) {
                if (z) {
                    int iMax = Math.max(i, 0);
                    int length2 = editable.length();
                    if (selectionStart < 0 || length2 < selectionStart || iMax < 0) {
                        selectionStart = -1;
                        int iMax2 = Math.max(i2, 0);
                        int length3 = editable.length();
                        if (selectionEnd >= 0 || length3 < selectionEnd || iMax2 < 0) {
                            selectionEnd = -1;
                            if (selectionStart != -1 && selectionEnd != -1) {
                            }
                        } else {
                            loop3: while (true) {
                                boolean z2 = false;
                                while (true) {
                                    if (iMax2 != 0) {
                                        while (true) {
                                            if (selectionEnd < length3) {
                                                char cCharAt = editable.charAt(selectionEnd);
                                                if (!z2) {
                                                    if (!Character.isSurrogate(cCharAt)) {
                                                        break;
                                                    }
                                                    if (Character.isLowSurrogate(cCharAt)) {
                                                        break loop3;
                                                    }
                                                    selectionEnd++;
                                                    z2 = true;
                                                } else {
                                                    break;
                                                }
                                            } else {
                                                selectionEnd = length3;
                                                if (z2) {
                                                    break;
                                                }
                                            }
                                        }
                                    } else {
                                        break loop3;
                                    }
                                    iMax2--;
                                    selectionEnd++;
                                }
                                iMax2--;
                                selectionEnd++;
                            }
                            selectionEnd = -1;
                            if (selectionStart != -1) {
                            }
                        }
                    } else {
                        loop0: while (true) {
                            boolean z3 = false;
                            while (true) {
                                if (iMax != 0) {
                                    while (true) {
                                        selectionStart--;
                                        if (selectionStart >= 0) {
                                            char cCharAt2 = editable.charAt(selectionStart);
                                            if (!z3) {
                                                if (!Character.isSurrogate(cCharAt2)) {
                                                    break;
                                                }
                                                if (Character.isHighSurrogate(cCharAt2)) {
                                                    break loop0;
                                                }
                                                z3 = true;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            selectionStart = 0;
                                            if (z3) {
                                                break;
                                            }
                                        }
                                    }
                                } else {
                                    break loop0;
                                }
                                iMax--;
                            }
                            iMax--;
                        }
                        selectionStart = -1;
                        int iMax22 = Math.max(i2, 0);
                        int length32 = editable.length();
                        if (selectionEnd >= 0) {
                            selectionEnd = -1;
                            if (selectionStart != -1) {
                            }
                        }
                    }
                } else {
                    selectionStart = Math.max(selectionStart - i, 0);
                    selectionEnd = Math.min(selectionEnd + i2, editable.length());
                }
                AbstractC51369Orp[] abstractC51369OrpArr = (AbstractC51369Orp[]) editable.getSpans(selectionStart, selectionEnd, AbstractC51369Orp.class);
                if (abstractC51369OrpArr != null && (length = abstractC51369OrpArr.length) > 0) {
                    int i3 = 0;
                    do {
                        AbstractC51369Orp abstractC51369Orp = abstractC51369OrpArr[i3];
                        int spanStart = editable.getSpanStart(abstractC51369Orp);
                        int spanEnd = editable.getSpanEnd(abstractC51369Orp);
                        selectionStart = Math.min(spanStart, selectionStart);
                        selectionEnd = Math.max(spanEnd, selectionEnd);
                        i3++;
                    } while (i3 < length);
                    int iMax3 = Math.max(selectionStart, 0);
                    int iMin = Math.min(selectionEnd, editable.length());
                    inputConnection.beginBatchEdit();
                    editable.delete(iMax3, iMin);
                    inputConnection.endBatchEdit();
                    return true;
                }
            }
        }
        return false;
    }

    private boolean A03(C53700QYb c53700QYb, CharSequence charSequence, int i, int i2) {
        if ((c53700QYb.A02 & 3) == 0) {
            InterfaceC55506RjX interfaceC55506RjX = this.A00;
            C51404Osb c51404OsbA00 = C53700QYb.A00(c53700QYb);
            int iA02 = c51404OsbA00.A02(8);
            if (iA02 != 0) {
                c51404OsbA00.A04.getShort(iA02 + c51404OsbA00.A00);
            }
            C54182Qxo c54182Qxo = (C54182Qxo) interfaceC55506RjX;
            ThreadLocal threadLocal = C54182Qxo.A01;
            if (threadLocal.get() == null) {
                threadLocal.set(AnonymousClass001.A0k());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = c54182Qxo.A00.hasGlyph(sb.toString());
            int i3 = c53700QYb.A02 & 4;
            int i4 = i3 | 1;
            if (zHasGlyph) {
                i4 = i3 | 2;
            }
            c53700QYb.A02 = i4;
        }
        return (c53700QYb.A02 & 3) == 2;
    }
}
