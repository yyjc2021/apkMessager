package p000X;

import android.text.InputFilter;
import android.text.Spanned;
import com.facebook.presence.note.models.MentionData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public final class DEU implements InputFilter {
    public final List A00;
    public final C41681s6 A01;
    public final C57162hE A02;
    public final Pattern A03;

    public DEU(C41681s6 c41681s6, C57162hE c57162hE) {
        this.A01 = c41681s6;
        this.A02 = c57162hE;
        Pattern patternCompile = Pattern.compile("\\n");
        C24750yX.A0C(patternCompile);
        this.A03 = patternCompile;
        this.A00 = AnonymousClass001.A0t();
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00e6, code lost:
    
        if (r1 == r18) goto L118;
     */
    @Override // android.text.InputFilter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        int i5;
        int i6;
        Object next;
        C24750yX.A0G(charSequence, 0);
        if (this.A03.matcher(charSequence).matches()) {
            C57162hE c57162hE = this.A02;
            if (c57162hE != null) {
                C169037vG.A09(this.A01, c57162hE);
            }
            return "";
        }
        if (spanned == null || (i5 = i2 - i) < (i6 = i4 - i3)) {
            return null;
        }
        List<MentionData> list = this.A00;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((MentionData) next).A00 + 1 == i3) {
                break;
            }
        }
        MentionData mentionData = (MentionData) next;
        if (mentionData != null) {
            if (AbstractC93734aB.A18(mentionData.A03, 1).equals(charSequence.subSequence(i, i2 - 1))) {
                return null;
            }
        }
        if (spanned.length() <= 0 && !list.isEmpty()) {
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            if ((list instanceof Collection) && list.isEmpty()) {
                return null;
            }
            for (MentionData mentionData2 : list) {
                int i7 = mentionData2.A00;
                if (i7 < charSequenceSubSequence.length()) {
                    String str = mentionData2.A03;
                    if (C24750yX.areEqual(charSequenceSubSequence.subSequence(i7, Math.min(i7 + str.length(), charSequenceSubSequence.length())), str)) {
                    }
                }
            }
            return null;
        }
        CharSequence charSequenceSubSequence2 = spanned.subSequence(i3, i4);
        int iA00 = 60 - (AbstractC26561Cfk.A00(spanned.toString()) - i6);
        int iA002 = AbstractC26561Cfk.A00((i < i2 ? charSequence.subSequence(i, i2) : charSequence).toString());
        if (iA00 > 0) {
            if (iA00 >= iA002) {
                return null;
            }
            if (i5 <= 1) {
                int i8 = iA00 + i;
                int i9 = i8 - 1;
                if (Character.isHighSurrogate(charSequence.charAt(i9))) {
                    i8 = i9;
                }
                return charSequence.subSequence(i, i8);
            }
        }
        return charSequenceSubSequence2;
    }
}
