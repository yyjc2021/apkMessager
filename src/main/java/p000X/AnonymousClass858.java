package p000X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;

/* renamed from: X.858, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass858 {
    public static final AnonymousClass858 A00 = new AnonymousClass858();

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CharSequence A00(Resources resources, InterfaceC1519178w interfaceC1519178w, InterfaceC22036AeY interfaceC22036AeY, CharSequence charSequence, int i) throws Resources.NotFoundException {
        InterfaceC22344Ak5 interfaceC22344Ak5;
        C0DK c0dk;
        CharSequence charSequence2;
        C24750yX.A0G(interfaceC1519178w, 2);
        C24750yX.A0G(charSequence, 3);
        C24750yX.A0G(interfaceC22036AeY, 4);
        if (!(interfaceC1519178w instanceof InterfaceC22344Ak5) || (interfaceC22344Ak5 = (InterfaceC22344Ak5) interfaceC1519178w) == null) {
            return charSequence;
        }
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
        StyleSpan styleSpan = new StyleSpan(1);
        C188498ua c188498ua = new C188498ua(interfaceC22036AeY, interfaceC22344Ak5, 1);
        boolean z = interfaceC22344Ak5 instanceof AnonymousClass859;
        if (z || (interfaceC22344Ak5 instanceof InterfaceC22343Ak4)) {
            c0dk = new C0DK(resources, new SpannableStringBuilder());
            c0dk.A03(charSequence);
            charSequence2 = "\u00a0";
        } else {
            if (interfaceC22344Ak5 instanceof InterfaceC22342Ak3) {
                c0dk = new C0DK(resources, new SpannableStringBuilder());
                if (!z) {
                    charSequence = ((AnonymousClass859) interfaceC22344Ak5).getText();
                } else if (interfaceC22344Ak5 instanceof InterfaceC22343Ak4) {
                    charSequence = resources.getText(((InterfaceC22343Ak4) interfaceC22344Ak5).BId());
                    C24750yX.A0C(charSequence);
                } else if (!(interfaceC22344Ak5 instanceof InterfaceC22342Ak3)) {
                    if (!(interfaceC22344Ak5 instanceof BWF)) {
                        throw new C0zg();
                    }
                    charSequence = "";
                }
                Object[] objArr = {foregroundColorSpan, c188498ua, styleSpan};
                if (charSequence.length() != 0) {
                    int i2 = 0;
                    int i3 = 0;
                    do {
                        c0dk.A05(objArr[i3], 18);
                        i3++;
                    } while (i3 < 3);
                    c0dk.A03(charSequence);
                    do {
                        c0dk.A01();
                        i2++;
                    } while (i2 < 3);
                }
                return c0dk.A00();
            }
            if (!(interfaceC22344Ak5 instanceof BWF)) {
                throw C18N.A16();
            }
            c0dk = new C0DK(resources, new SpannableStringBuilder());
            charSequence2 = ((BWF) interfaceC22344Ak5).A02;
        }
        c0dk.A03(charSequence2);
        if (!z) {
        }
        Object[] objArr2 = {foregroundColorSpan, c188498ua, styleSpan};
        if (charSequence.length() != 0) {
        }
        return c0dk.A00();
    }
}
