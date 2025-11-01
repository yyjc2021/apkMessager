package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.note.presentation.models.NoteBubbleStyle;
import com.facebook.presence.note.presentation.models.NotePresentation;
import com.facebook.presence.note.presentation.models.NotePresentationDecoration;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.3qS */
/* loaded from: classes3.dex */
public final class C81543qS extends C1H4 {
    public final FbUserSession A00;
    public final P1N A01;
    public final AbstractC127115ys A02;
    public final MigColorScheme A03;
    public final Note A04;
    public final NotePrompt A05;
    public final String A06;
    public final List A07;

    public C81543qS(FbUserSession fbUserSession, P1N p1n, AbstractC127115ys abstractC127115ys, MigColorScheme migColorScheme, Note note, NotePrompt notePrompt, String str, List list) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        this.A00 = fbUserSession;
        this.A03 = migColorScheme;
        this.A04 = note;
        this.A05 = notePrompt;
        this.A06 = str;
        this.A01 = p1n;
        this.A07 = list;
        this.A02 = abstractC127115ys;
    }

    public static final int A05(InterfaceC881248q interfaceC881248q) {
        Context context = interfaceC881248q.AgU().A0C;
        C24750yX.A0C(context);
        if (AbstractC480629q.A05(context)) {
            return C01882._name_removed__res_0x7f190067;
        }
        return 2132344848;
    }

    public static final int A06(InterfaceC881248q interfaceC881248q) {
        Context context = interfaceC881248q.AgU().A0C;
        C24750yX.A0C(context);
        return AbstractC480629q.A05(context) ? C01882._name_removed__res_0x7f1900e8 : C01882._name_removed__res_0x7f19000f;
    }

    public static final C26T A07(FbUserSession fbUserSession, InterfaceC881248q interfaceC881248q, List list) {
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61682qx(C0RG.A0N, 1, Double.doubleToRawLongBits(-6.0d))), new C61682qx(C0RG.A15, 1, Double.doubleToRawLongBits(-9.0d)));
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4 = new C2H4(c41681s6AgU, new ArrayList());
        c2h4.A00(new C62S(fbUserSession, list));
        return C2H5.A0H(c41681s6AgU, c2h4, c29x, null, null, null, null, null, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A08(C1GB c1gb, InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, C81543qS c81543qS, String str) {
        float f;
        NotePresentation notePresentation;
        float f2;
        NotePresentation notePresentation2;
        NotePresentation notePresentation3;
        if (!AbstractC480629q.A05(AbstractC480329m.A00(interfaceC881248q))) {
            P1N p1n = c81543qS.A01;
            Object obj = p1n != null ? p1n.A04 : null;
            AbstractC272018e.A05(68418);
            AbstractC127115ys abstractC127115ys = c81543qS.A02;
            if (abstractC127115ys != null) {
                f = abstractC127115ys instanceof AnonymousClass348 ? 12.0f : 0.0f;
            }
            C28u c28u = C28u.CENTER;
            C29Y c29y = C29X.A02;
            long jA05 = AbstractC480029j.A05(interfaceC881248q, A06(interfaceC881248q));
            Integer num = C0RG.A0j;
            C29X c29x = new C29X(null, new C61682qx(num, 0, jA05));
            long jA052 = AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f19003e);
            Integer num2 = C0RG.A0C;
            C29X c29x2 = new C29X(new C29X(new C29X(new C29X(c29x, new C61682qx(num2, 0, jA052)), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61682qx(num2, 1, Double.doubleToRawLongBits(-8.0d))), new C61682qx(C0RG.A0N, 1, Double.doubleToRawLongBits(-14.0d)));
            C41681s6 c41681s6AgU = interfaceC881248q.AgU();
            C2H4 c2h4 = new C2H4(c41681s6AgU, new ArrayList());
            FbUserSession fbUserSession = c81543qS.A00;
            Note note = c81543qS.A04;
            NoteBubbleStyle noteBubbleStyle = (note == null || (notePresentation = note.A0D) == null) ? null : notePresentation.A00;
            Integer num3 = C0RG.A01;
            boolean zA05 = C35791gc.A05(fbUserSession, (note != null ? note.A0C : null) == NoteTypeEnum.A03);
            C29X c29x3 = new C29X(new C29X(null, new C61682qx(num, 0, AbstractC480029j.A05(c2h4, A06(c2h4)))), new C61682qx(C0RG.A0A, 0, Double.doubleToRawLongBits(f)));
            C29X c29x4 = C81613qa.A0C;
            c2h4.A00(new C81613qa(fbUserSession, p1n, c29x3, migColorScheme, noteBubbleStyle, null, null, Boolean.valueOf(zA05), num3, null, new C22394Aku(0, c1gb, c81543qS, obj), new C22402Al2(c2h4, c81543qS, str, 1)));
            return C2H5.A0g(c41681s6AgU, c2h4, c29x2, null, null, c28u, null, null, false);
        }
        P1N p1n2 = c81543qS.A01;
        Object obj2 = p1n2 != null ? p1n2.A04 : null;
        Note note2 = c81543qS.A04;
        NotePresentationDecoration notePresentationDecoration = (note2 == null || (notePresentation3 = note2.A0D) == null) ? null : notePresentation3.A01;
        float f3 = 0.0f;
        float f4 = obj2 != null ? 4.0f : 0.0f;
        if (notePresentationDecoration != null) {
            f2 = notePresentationDecoration.A01;
            if (f2 > 0.0f) {
                f2 = 0.0f;
            }
        } else {
            f2 = 0.0f;
        }
        float f5 = -f2;
        if (f5 > 0.0f && f5 < 4.0f) {
            f5 = 4.0f;
        }
        List list = c81543qS.A07;
        float f6 = (list == null || list.size() <= 2) ? 0.0f : 4.0f;
        AbstractC127115ys abstractC127115ys2 = c81543qS.A02;
        if (abstractC127115ys2 != null && (abstractC127115ys2 instanceof AnonymousClass348)) {
            f3 = 12.0f;
        }
        float fMax = (-4.0f) + f3 + Math.max(f4, Math.max(f5, f6));
        C29X c29x5 = C81613qa.A0C;
        FbUserSession fbUserSession2 = c81543qS.A00;
        NoteBubbleStyle noteBubbleStyle2 = (note2 == null || (notePresentation2 = note2.A0D) == null) ? null : notePresentation2.A00;
        Integer num4 = C0RG.A01;
        C22402Al2 c22402Al2 = new C22402Al2(interfaceC881248q, c81543qS, str, 2);
        C29Y c29y2 = C29X.A02;
        return new C81613qa(fbUserSession2, p1n2, C61682qx.A00(C61682qx.A00(new C29X(C61682qx.A00(null, C0RG.A0j, 0, AbstractC480029j.A05(interfaceC881248q, A06(interfaceC881248q))), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), C0RG.A0C, 1, Double.doubleToRawLongBits(-8.0d)), C0RG.A0N, 1, Double.doubleToRawLongBits(fMax)), migColorScheme, noteBubbleStyle2, null, null, false, num4, null, new C22428AlS(13, c1gb, notePresentationDecoration, obj2, c81543qS), c22402Al2);
    }

    public static final C2H9 A09(InterfaceC881248q interfaceC881248q, U9Q u9q, MigColorScheme migColorScheme, CharSequence charSequence, int i) {
        C2HE c2heA05 = C2H9.A05(interfaceC881248q.AgU(), 0);
        c2heA05.A2q(charSequence);
        c2heA05.A01.A06 = 0.9f;
        c2heA05.A2o(C29T.A0B);
        c2heA05.A2g(i);
        c2heA05.A1s(AnonymousClass277.TOP, 0.0f);
        c2heA05.A1E(A05(interfaceC881248q));
        c2heA05.A2l(C29W.A02);
        c2heA05.A1o(C28u.CENTER);
        c2heA05.A2n(u9q);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2i(TextUtils.TruncateAt.END);
        return c2heA05.A2N();
    }

    public static final C127205z1 A0A(InterfaceC881248q interfaceC881248q, MigColorScheme migColorScheme, C81543qS c81543qS, String str, String str2, boolean z, boolean z2) {
        FbUserSession fbUserSession = c81543qS.A00;
        Context context = interfaceC881248q.AgU().A0C;
        C24750yX.A0C(context);
        return new C127205z1(fbUserSession, C29T.A0B, migColorScheme, AbstractC49822Hj.A04(C29T.A0C), A0B(c81543qS), str, str2, C0CS.A00(context, 8.0f), AbstractC480029j.A05(interfaceC881248q, 2132344832), AbstractC480029j.A05(interfaceC881248q, C01882._name_removed__res_0x7f190008), Double.doubleToRawLongBits(64.0d), Double.doubleToRawLongBits(12.0d), z, z2, false);
    }

    public static final Integer A0B(C81543qS c81543qS) {
        NotePresentation notePresentation;
        Note note = c81543qS.A04;
        if (note == null || (notePresentation = note.A0D) == null) {
            P1N p1n = c81543qS.A01;
            if (p1n != null) {
                return (Integer) p1n.A05;
            }
            return null;
        }
        NoteBubbleStyle noteBubbleStyle = notePresentation.A00;
        if (noteBubbleStyle != null) {
            return noteBubbleStyle.A01;
        }
        return null;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29Y c29y = C29X.A02;
        return new C81573qV(new C29X(new C29X(null, new C61682qx(C0RG.A0j, 0, AbstractC480029j.A05(c479229a, A06(c479229a)))), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C4MA(this, 1));
    }
}
