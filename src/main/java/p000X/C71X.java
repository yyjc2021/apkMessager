package p000X;

import android.content.res.ColorStateList;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.71X */
/* loaded from: classes4.dex */
public final class C71X implements InterfaceC164367m2 {
    public final Fragment A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C146686sy A06;
    public final C146676sx A07;
    public final InterfaceC30112E8y A08;
    public final boolean A09;
    public final int A0A;
    public final ColorStateList A0B;
    public final ColorStateList A0C;
    public final View A0D;
    public final AbstractC89334Eq A0E;
    public final StickerSuggestionsController A0F;
    public final C147436uE A0G;
    public final C141166iz A0H;
    public final C146696sz A0I;
    public final C146646su A0J;
    public final C146426sY A0K;
    public final InterfaceC30135E9v A0L;
    public final EAP A0M;
    public final InterfaceC163967lM A0N;
    public final EBO A0O;
    public final InterfaceC30112E8y A0P;
    public final InterfaceC30112E8y A0Q;
    public final InterfaceC30112E8y A0R;
    public final InterfaceC30112E8y A0S;
    public final InterfaceC30112E8y A0T;
    public final C71W A0U;
    public final C6XG A0V;
    public final Integer A0W;
    public final Integer A0X;
    public final List A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final boolean A0e;
    public final boolean A0f;
    public final boolean A0g;

    public C71X(ColorStateList colorStateList, ColorStateList colorStateList2, View view, Fragment fragment, AbstractC89334Eq abstractC89334Eq, FbUserSession fbUserSession, StickerSuggestionsController stickerSuggestionsController, C147436uE c147436uE, C141166iz c141166iz, C146686sy c146686sy, C146676sx c146676sx, C146696sz c146696sz, C146646su c146646su, C146426sY c146426sY, InterfaceC30135E9v interfaceC30135E9v, EAP eap, InterfaceC163967lM interfaceC163967lM, EBO ebo, InterfaceC30112E8y interfaceC30112E8y, InterfaceC30112E8y interfaceC30112E8y2, InterfaceC30112E8y interfaceC30112E8y3, InterfaceC30112E8y interfaceC30112E8y4, InterfaceC30112E8y interfaceC30112E8y5, InterfaceC30112E8y interfaceC30112E8y6, C71W c71w, C6XG c6xg, Integer num, Integer num2, List list, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C24750yX.A0G(interfaceC30135E9v, 1);
        C24750yX.A0G(interfaceC30112E8y2, 7);
        C24750yX.A0G(ebo, 13);
        C24750yX.A0G(list, 27);
        this.A0L = interfaceC30135E9v;
        this.A0W = num;
        this.A0c = z;
        this.A0g = z2;
        this.A0e = z3;
        this.A0T = interfaceC30112E8y;
        this.A0R = interfaceC30112E8y2;
        this.A0Q = interfaceC30112E8y3;
        this.A0P = interfaceC30112E8y4;
        this.A0S = interfaceC30112E8y5;
        this.A0C = colorStateList;
        this.A0B = colorStateList2;
        this.A0O = ebo;
        this.A0U = c71w;
        this.A0H = c141166iz;
        this.A08 = interfaceC30112E8y6;
        this.A0Z = z4;
        this.A0d = z5;
        this.A0b = z6;
        this.A0a = z7;
        this.A0A = i;
        this.A0X = num2;
        this.A0Y = list;
        this.A0D = view;
        this.A00 = fragment;
        this.A0N = interfaceC163967lM;
        this.A0K = c146426sY;
        this.A09 = z8;
        this.A0F = stickerSuggestionsController;
        this.A0E = abstractC89334Eq;
        this.A01 = fbUserSession;
        this.A0M = eap;
        this.A0J = c146646su;
        this.A07 = c146676sx;
        this.A0I = c146696sz;
        this.A06 = c146686sy;
        this.A0V = c6xg;
        this.A0f = z9;
        this.A0G = c147436uE;
        this.A03 = C273518x.A00(66289);
        this.A04 = C273518x.A00(68452);
        this.A05 = C273518x.A00(148138);
        this.A02 = C273318u.A00(68981);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x018b  */
    @Override // p000X.InterfaceC164367m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s6, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        boolean z;
        boolean z2;
        int iIntValue;
        boolean zA1Y;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        EmojiSet emojiSet;
        ImmutableList immutableList;
        Object next;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, interfaceC1518978u);
        C18O.A1L(capabilities, 2, abstractC89334Eq);
        C24750yX.A0G(c4h5, 4);
        C1509770r c1509770r = (C1509770r) interfaceC1518978u.AW9(C1509770r.class);
        C147186tn c147186tnA01 = InterfaceC1518978u.A01(interfaceC1518978u);
        String strA0r = AbstractC93744aC.A0r(this.A0O.getText().toString());
        C22393Akt c22393Akt = new C22393Akt(27, c1509770r, this);
        C22393Akt c22393Akt2 = new C22393Akt(28, c1509770r, this);
        InterfaceC30112E8y interfaceC30112E8y = this.A08;
        if (interfaceC30112E8y != null) {
            boolean z8 = this.A09;
            C146606sq c146606sq = (C146606sq) C273418w.A0D(this.A04);
            z = z8 ? c146606sq.A07(capabilities) : c146606sq.A05(c1509770r.A00, capabilities);
        }
        if (capabilities.A00(4)) {
            z2 = this.A09 ? false : true;
        }
        Integer num = this.A0W;
        if (num == null) {
            iIntValue = 0;
        } else if (num.intValue() != 0) {
            iIntValue = num.intValue();
        } else if (z) {
            iIntValue = 2132018328;
        } else {
            iIntValue = 2132033680;
            if (z2) {
                iIntValue = 2132032701;
            }
        }
        boolean z9 = c1509770r.A02;
        if (z9 && capabilities.A00(4)) {
            C0M4 c0m4 = this.A05.A00;
            ((MobileConfigUnsafeContext) C1CO.A09(c0m4)).Bfl(36322937854381606L);
            ((MobileConfigUnsafeContext) C1CO.A09(c0m4)).Bfl(36322937854316069L);
        }
        ThreadKey threadKey = c1509770r.A00;
        if (threadKey != null) {
            C146646su c146646su = this.A0J;
            zA1Y = C18O.A1Y(c146646su != null ? Boolean.valueOf(c146646su.A02(threadKey, capabilities)) : null, zA0Q);
        } else {
            zA1Y = false;
        }
        C272118f.A01(68494);
        FbUserSession fbUserSession = this.A01;
        boolean zA1X = C18N.A1X(C1CO.A03(), 72341302397835992L);
        if (zA1Y) {
            z3 = C18N.A1X(C1CO.A03(), 72341598750580002L);
        }
        C141166iz c141166iz = this.A0H;
        if (c141166iz != null) {
            z4 = (c141166iz.A00() ^ true) == zA0Q;
        }
        if (this.A0G != null) {
            z5 = C18N.A1X(C1CO.A08(), 36326279338810388L) == zA0Q;
        }
        ColorStateList colorStateList = this.A0C;
        ColorStateList colorStateList2 = this.A0B;
        InterfaceC22548AnS interfaceC22548AnS = c147186tnA01.A03;
        C24750yX.A0C(interfaceC22548AnS);
        InterfaceC30135E9v interfaceC30135E9v = this.A0L;
        int iCsH = interfaceC22548AnS.CsH(C0RG.A0e);
        int i = c147186tnA01.A00;
        InterfaceC163967lM interfaceC163967lM = this.A0N;
        InterfaceC30112E8y interfaceC30112E8y2 = this.A0P;
        InterfaceC30112E8y interfaceC30112E8y3 = this.A0T;
        InterfaceC30112E8y interfaceC30112E8y4 = this.A0R;
        InterfaceC30112E8y interfaceC30112E8y5 = this.A0Q;
        InterfaceC30112E8y interfaceC30112E8y6 = this.A0S;
        boolean z10 = this.A0c;
        C0M4 c0m42 = this.A04.A00;
        C146606sq c146606sq2 = (C146606sq) c0m42.get();
        if (this.A0g && capabilities.A00(59) && ((AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class)).A03) {
            z6 = true;
            if (((C2IP) C273418w.A0D(this.A03)).Bbp(strA0r)) {
            }
        } else {
            z6 = false;
        }
        if (this.A0e) {
            z7 = ((AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class)).A03;
        }
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A00, new C480229l(interfaceC22548AnS.CsH(C0RG.A0u)), 2));
        C71W c71w = this.A0U;
        C146646su c146646su2 = this.A0J;
        boolean zA1X2 = c146646su2 != null ? C18N.A1X(C146646su.A00(c146646su2), 36324170510390625L) : false;
        boolean z11 = this.A0d;
        C273418w.A0G(this.A02);
        boolean zA1X3 = C18N.A1X(C1CO.A03(), 72342633837831137L);
        Integer num2 = this.A0X;
        boolean z12 = this.A0Z;
        boolean z13 = this.A0b;
        C70D c70d = (C70D) interfaceC1518978u.AWb(C70D.class);
        if (c70d == null || (immutableList = c70d.A01) == null) {
            emojiSet = null;
        } else {
            Iterator<E> it = immutableList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((EmojiSet) next).A00()) {
                    break;
                }
            }
            emojiSet = (EmojiSet) next;
        }
        boolean z14 = this.A0a;
        int i2 = this.A0A;
        List list = this.A0Y;
        View view = this.A0D;
        Fragment fragment = this.A00;
        C146426sY c146426sY = this.A0K;
        boolean z15 = this.A09;
        C146606sq c146606sq3 = (C146606sq) c0m42.get();
        return new C25237Bso(colorStateList2, colorStateList, view, fragment, this.A0E, fbUserSession, null, c29x, null, this.A0F, threadKey, c146606sq2, c146426sY, emojiSet, interfaceC22548AnS, capabilities, c4h5, interfaceC30135E9v, this.A0M, interfaceC163967lM, interfaceC30112E8y3, interfaceC30112E8y4, interfaceC30112E8y6, interfaceC30112E8y5, interfaceC30112E8y, interfaceC30112E8y2, c71w, this.A0V, Boolean.valueOf(z), num2, strA0r, "", "happy", list, c22393Akt, c22393Akt2, iIntValue, iCsH, i, i2, z9, z10, zA1X3, z6, z4, z7, z, z12, z13, z14, z11, false, zA0Q, zA0Q, z15 ? c146606sq3.A08(capabilities) : c146606sq3.A06(threadKey, capabilities), zA1Y, zA1X2, c1509770r.A04, zA1X, z3, this.A0f, z5);
    }

    @Override // p000X.InterfaceC164367m2
    public /* synthetic */ C1GB AKY(C41681s6 c41681s6, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        return null;
    }

    @Override // p000X.InterfaceC164367m2
    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        boolean z = ((C1509770r) interfaceC1518978u.AW9(C1509770r.class)).A01;
        C71W c71w = this.A0U;
        if (!z) {
            c71w.A00 = "";
            return z;
        }
        if (!(!AbstractC18130li.A0Q(c71w.A00))) {
            c71w.A00 = C18O.A0e();
            c71w.A03.clear();
        }
        return z;
    }
}
