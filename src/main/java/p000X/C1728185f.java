package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.util.List;
import java.util.Map;

/* renamed from: X.85f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1728185f implements InterfaceC22152Agc {
    public final FbUserSession A00;
    public final InterfaceC22031AeT A01;
    public final AnonymousClass709 A02;
    public final InterfaceC22180Ah9 A03;
    public final C46F A04;
    public final InterfaceC22046Aei A05;
    public final InterfaceC21904AcO A06;
    public final C7t9 A07;
    public final InterfaceC22290AjA A08;
    public final InterfaceC22073Af9 A09;
    public final InterfaceC22189AhI A0A;
    public final InterfaceC22076AfC A0B;
    public final InterfaceC147926v3 A0C;
    public final C1727985d A0D;
    public final InterfaceC22192AhL A0E;
    public final C08Q A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final InterfaceC22045Aeh A0I;
    public final InterfaceC22151Agb A0J;
    public final InterfaceC22151Agb A0K;
    public final C167867tI A0L;

    public C1728185f(FbUserSession fbUserSession, InterfaceC22031AeT interfaceC22031AeT, InterfaceC22180Ah9 interfaceC22180Ah9, C46F c46f, InterfaceC22045Aeh interfaceC22045Aeh, InterfaceC22046Aei interfaceC22046Aei, InterfaceC21904AcO interfaceC21904AcO, C7t9 c7t9, InterfaceC22290AjA interfaceC22290AjA, InterfaceC22073Af9 interfaceC22073Af9, InterfaceC22151Agb interfaceC22151Agb, InterfaceC22151Agb interfaceC22151Agb2, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, InterfaceC147926v3 interfaceC147926v3, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, C08Q c08q, boolean z, boolean z2) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(interfaceC22290AjA, 2);
        C24750yX.A0G(interfaceC147926v3, 10);
        C24750yX.A0G(interfaceC22046Aei, 11);
        C24750yX.A0G(interfaceC21904AcO, 15);
        this.A00 = fbUserSession;
        this.A08 = interfaceC22290AjA;
        this.A07 = c7t9;
        this.A0K = interfaceC22151Agb;
        this.A0J = interfaceC22151Agb2;
        this.A0A = interfaceC22189AhI;
        this.A0D = c1727985d;
        this.A0H = z;
        this.A0B = interfaceC22076AfC;
        this.A0C = interfaceC147926v3;
        this.A05 = interfaceC22046Aei;
        this.A0F = c08q;
        this.A0I = interfaceC22045Aeh;
        this.A04 = c46f;
        this.A06 = interfaceC21904AcO;
        this.A03 = interfaceC22180Ah9;
        this.A09 = interfaceC22073Af9;
        this.A01 = interfaceC22031AeT;
        this.A0E = interfaceC22192AhL;
        this.A0G = z2;
        this.A02 = AnonymousClass709.A0T;
        this.A0L = new C167867tI();
    }

    @Override // p000X.InterfaceC22152Agc
    public /* bridge */ /* synthetic */ InterfaceC21903AcN B9o() {
        return this.A02;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014b  */
    @Override // p000X.InterfaceC22152Agc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB Cq3(C44101wk c44101wk, C6BA c6ba, InterfaceC21908AcS interfaceC21908AcS, List list, int i) throws Resources.NotFoundException {
        boolean z;
        int i2;
        CharSequence string;
        C4ZN c4znAsW;
        Boolean boolValueOf;
        boolean z2;
        boolean z3;
        boolean z4;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(c6ba, 1);
        C24750yX.A0G(interfaceC21908AcS, 2);
        C24750yX.A0G(list, 4);
        if (!this.A0L.BZY(interfaceC21908AcS, i)) {
            return null;
        }
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C5WZ c5wz = (C5WZ) c131016Ek.A00;
        String str = c5wz.A0A;
        String string2 = str;
        if (str == null || str.length() == 0) {
            string2 = c5wz.A01.toString();
            C24750yX.A0C(string2);
        }
        C142676lq c142676lq = (C142676lq) c131016Ek.A01.A01.A00(C142676lq.A01);
        InterfaceC22151Agb interfaceC22151Agb = (c142676lq != null ? c142676lq.A00 : null) == EnumC142686lr.A03 ? this.A0J : this.A0K;
        InterfaceC22045Aeh interfaceC22045Aeh = this.A0I;
        Long lValueOf = interfaceC22045Aeh != null ? Long.valueOf(interfaceC22045Aeh.AZn(interfaceC21908AcS)) : null;
        boolean z5 = c5wz.A0F;
        if (z5 && c5wz.A04 == C2ZY.A04) {
            z = true;
            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525009409428L)) {
            }
        } else {
            z = false;
        }
        FbUserSession fbUserSession = this.A00;
        C4A5 c4a5A03 = C1CO.A03();
        String strA0Z = AbstractC10760Rg.A0Z("kcomponent_", string2);
        boolean z6 = this.A0H;
        ImmutableList immutableList = c5wz.A01;
        Object objA0U = AbstractC12100Xa.A0U(immutableList);
        C24750yX.A0C(objA0U);
        Photo photo = (Photo) objA0U;
        C186288pk c186288pk = (C186288pk) c5wz.B09(C113925Wb.A00);
        if (c186288pk == null || (string = (CharSequence) c186288pk.A00) == null || string.length() <= 0) {
            Resources resources = c44101wk.A0C.getResources();
            if (((Photo) AbstractC12100Xa.A0U(immutableList)).A0K) {
                i2 = C0424R.string.mapbox_offline_error_region_definition_invalid;
                if (z5) {
                    i2 = 2132032903;
                }
            } else {
                i2 = C0424R.string.mapbox_style_dark;
                if (z5) {
                    i2 = 2132032904;
                }
            }
            string = resources.getString(i2);
            C24750yX.A0C(string);
        }
        InterfaceC147926v3 interfaceC147926v3 = this.A0C;
        Object objA0U2 = AbstractC12100Xa.A0U(immutableList);
        C24750yX.A0C(objA0U2);
        Map mapAyZ = interfaceC147926v3.AyZ(fbUserSession, c5wz, (Photo) objA0U2);
        InterfaceC22290AjA interfaceC22290AjA = this.A08;
        Context context = c44101wk.A0C;
        C24750yX.A0C(context);
        int iB5R = interfaceC22290AjA.B5R(context);
        if (interfaceC22151Agb != null) {
            c4znAsW = interfaceC22151Agb.AsW(c5wz);
            boolValueOf = Boolean.valueOf(interfaceC22151Agb.D7o(c5wz));
        } else {
            c4znAsW = null;
            boolValueOf = null;
        }
        int iBMQ = interfaceC22290AjA.BMQ(context, c5wz);
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C24750yX.A0D(interfaceC84623wX);
        InterfaceC22189AhI interfaceC22189AhI = this.A0A;
        InterfaceC22076AfC interfaceC22076AfC = this.A0B;
        ContextChain contextChain = new ContextChain((ContextChain) null, MDo.__redex_internal_original_name, "VitoSinglePhotoMessageRenderer");
        if (C6E4.A02(c5wz)) {
            z2 = ((MobileConfigUnsafeContext) c4a5A03).Ac4(72342496398615371L) ? false : true;
        }
        C2ZY c2zy = c5wz.A04;
        InterfaceC22046Aei interfaceC22046Aei = this.A05;
        String str2 = c5wz.A08;
        C08Q c08q = this.A0F;
        if (str2 == null || str2.length() == 0) {
            z3 = c2zy == C2ZY.A07;
        }
        C46F c46f = this.A04;
        InterfaceC21904AcO interfaceC21904AcO = this.A06;
        InterfaceC22180Ah9 interfaceC22180Ah9 = this.A03;
        InterfaceC22031AeT interfaceC22031AeT = this.A01;
        if (interfaceC22031AeT != null) {
            z4 = interfaceC22031AeT.BZK(context);
        }
        C1728385h c1728385h = new C1728385h(fbUserSession, contextChain, interfaceC84623wX, null, null, c4znAsW, null, c6ba, interfaceC22180Ah9, c46f, interfaceC22046Aei, interfaceC21904AcO, c2zy, photo, interfaceC22189AhI, interfaceC22076AfC, this.A0D, this.A0E, AnonymousClass277.RIGHT, boolValueOf, Boolean.valueOf(z3), string, lValueOf, Long.valueOf(((AbstractC187088rA) c5wz).A02), str, str2, "vito_photo_message_component", mapAyZ, new C186698qT(47, interfaceC21908AcS, this), new C1728285g(interfaceC21908AcS, this), c08q, iB5R, iBMQ, z2, z6, z5, false, z, z4, false, false, this.A0G);
        AbstractC138016dJ.A01(c1728385h, strA0Z);
        return c1728385h;
    }
}
