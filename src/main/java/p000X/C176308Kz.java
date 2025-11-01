package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.8Kz */
/* loaded from: classes5.dex */
public final class C176308Kz extends AbstractC197339Rg {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C205979ps A0E;
    public InterfaceC22214Ahr A0F;
    public AbstractC89654Ge A0G;
    public AbstractC1929398j A0H;
    public InterfaceC22021AeJ A0I;
    public String A0J;
    public String A0K;

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C208259uf A00(C176308Kz c176308Kz) {
        boolean z;
        boolean z2;
        VideoChatLink videoChatLink;
        if (C8r3.A0T(c176308Kz)) {
            C186868qk c186868qk = (C186868qk) C8r3.A0O(c176308Kz);
            C208259uf c208259uf = new C208259uf();
            C2N6.A06(c186868qk);
            c208259uf.A08 = c186868qk.A08;
            c208259uf.A09 = c186868qk.A09;
            c208259uf.A00 = c186868qk.A00;
            c208259uf.A0A = c186868qk.A0A;
            c208259uf.A0B = c186868qk.A0B;
            c208259uf.A0C = c186868qk.A0C;
            c208259uf.A0D = c186868qk.A0D;
            c208259uf.A0E = c186868qk.A0E;
            c208259uf.A0F = c186868qk.A0F;
            c208259uf.A0G = c186868qk.A0G;
            c208259uf.A06 = c186868qk.A06;
            c208259uf.A07 = c186868qk.A07;
            c208259uf.A04 = c186868qk.A04;
            c208259uf.A01 = c186868qk.A01;
            c208259uf.A02 = c186868qk.A02;
            c208259uf.A03 = c186868qk.A03;
            c208259uf.A0H = c186868qk.A0H;
            c208259uf.A0I = c186868qk.A0I;
            c208259uf.A0J = c186868qk.A0J;
            c208259uf.A0K = c186868qk.A0K;
            c208259uf.A0L = c186868qk.A0L;
            c208259uf.A05 = c186868qk.A05;
            return c208259uf;
        }
        FbUserSession fbUserSession = c176308Kz.A01;
        C40611px c40611px = (C40611px) AbstractC29061Hl.A04(c176308Kz.A00, fbUserSession, 66479);
        C208259uf c208259uf2 = new C208259uf();
        c208259uf2.A06 = c176308Kz.A0J;
        UserKey userKeyA08 = ((C40611px) AbstractC29061Hl.A04(c176308Kz.A00, c176308Kz.A01, 66479)).A08();
        c208259uf2.A07 = userKeyA08 != null ? userKeyA08.f3830id : null;
        CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) C8r3.A0M(c176308Kz).A00(CryptoE2eeModel.class);
        boolean z3 = false;
        if (cryptoE2eeModel != null) {
            z = cryptoE2eeModel.mode == 2;
        }
        c208259uf2.A0A = z;
        if (c40611px.A0F() || (videoChatLink = c40611px.A01) == null) {
            z2 = false;
        } else {
            boolean z4 = videoChatLink.A0X;
            z2 = true;
            if (z4) {
            }
        }
        c208259uf2.A0E = z2;
        c208259uf2.A0D = c40611px.A0I();
        C273418w.A0G(c176308Kz.A07);
        c208259uf2.A08 = C189648wY.A00(fbUserSession);
        AbstractC165617oR.A19(c176308Kz.A07, fbUserSession, 0);
        c208259uf2.A09 = ((C40611px) C1C7.A05(fbUserSession, 66479)).A0F();
        if (((C40611px) AbstractC29061Hl.A04(c176308Kz.A00, c176308Kz.A01, 66479)).A0E()) {
            C273418w.A0G(c176308Kz.A06);
        }
        c208259uf2.A0C = false;
        String str = c176308Kz.A0K;
        boolean zEquals = "ROSTER_TYPE_HALO_CALL_CONTROLS".equals(str);
        boolean z5 = !zEquals;
        c208259uf2.A0I = z5;
        c208259uf2.A0F = z5;
        c208259uf2.A0B = zEquals;
        if (!zEquals && !"ROSTER_TYPE_HALO_CALL_CONTROLS_DRAWER".equals(str)) {
            z3 = true;
        }
        c208259uf2.A0G = z3;
        if (c176308Kz.A07() && c176308Kz.A06()) {
            c208259uf2.A0H = true;
            return c208259uf2;
        }
        c208259uf2.A0K = c176308Kz.A06();
        c208259uf2.A0L = c176308Kz.A07();
        return c208259uf2;
    }

    public static final ImmutableList A01(C176308Kz c176308Kz) {
        C40611px c40611pxA0L = C8r3.A0L(c176308Kz);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableList = c40611pxA0L.A02;
        if (immutableList != null) {
            builder.addAll(immutableList);
        }
        return C1C4.A01(builder);
    }

    public static final void A02(C176308Kz c176308Kz) {
        String str;
        FbUserSession fbUserSession = c176308Kz.A01;
        C40611px c40611px = (C40611px) AbstractC29061Hl.A04(c176308Kz.A00, fbUserSession, 66479);
        UserKey userKeyA08 = c40611px.A08();
        if (userKeyA08 == null || (str = userKeyA08.f3830id) == null || str.length() == 0) {
            return;
        }
        InterfaceC22021AeJ interfaceC22021AeJ = c176308Kz.A0I;
        if (interfaceC22021AeJ != null) {
            ((C8LV) C273418w.A0D(c176308Kz.A04)).A02(interfaceC22021AeJ);
        }
        c176308Kz.A0I = new AGD(c176308Kz);
        C8LV c8lv = (C8LV) C273418w.A0D(c176308Kz.A04);
        InterfaceC22021AeJ interfaceC22021AeJ2 = c176308Kz.A0I;
        if (interfaceC22021AeJ2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c8lv.A04.add(interfaceC22021AeJ2);
        C8LV c8lv2 = (C8LV) C273418w.A0D(c176308Kz.A04);
        UserKey userKeyA082 = c40611px.A08();
        if (userKeyA082 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c8lv2.A01(fbUserSession, AbstractC93734aB.A09(userKeyA082.f3830id));
    }

    public static final void A03(C176308Kz c176308Kz) {
        List listA05 = C8R2.A05(AbstractC165637oT.A0i(((AbstractC191338zW) c176308Kz).A00));
        ImmutableList.Builder builder = ImmutableList.builder();
        FbUserSession fbUserSession = c176308Kz.A01;
        Context context = c176308Kz.A00;
        Iterator it = ((C190238xc) AbstractC29061Hl.A04(context, fbUserSession, 66503)).A01.iterator();
        while (it.hasNext()) {
            builder.add((Object) ((C46114Lqg) it.next()).A01);
        }
        C200419eK c200419eK = (C200419eK) AbstractC29061Hl.A04(context, fbUserSession, 66975);
        C273418w.A0G(c176308Kz.A0A);
        C208259uf c208259ufA00 = A00(c176308Kz);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) listA05);
        c208259ufA00.A01 = immutableListCopyOf;
        C2N6.A07(immutableListCopyOf, "participants");
        c208259ufA00.A00 = A01(c176308Kz);
        c208259ufA00.A06 = c176308Kz.A0J;
        UserKey userKeyA08 = C8r3.A0L(c176308Kz).A08();
        c208259ufA00.A07 = userKeyA08 != null ? userKeyA08.f3830id : null;
        C51192Og c51192Og = c200419eK.A00;
        c208259ufA00.A02 = c51192Og.size() > 0 ? ImmutableList.copyOf((Collection) c51192Og.keySet()) : null;
        ImmutableList immutableListBuild = builder.build();
        c208259ufA00.A03 = immutableListBuild;
        C2N6.A07(immutableListBuild, "raisedHandQueue");
        c208259ufA00.A04 = AbstractC165607oQ.A0y(c200419eK.A03);
        C186868qk.A00(c208259ufA00, c176308Kz);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C176308Kz c176308Kz) {
        boolean z;
        C40611px c40611pxA0L = C8r3.A0L(c176308Kz);
        VideoChatLink videoChatLink = c40611pxA0L.A01;
        if (videoChatLink != null) {
            C208259uf c208259ufA00 = A00(c176308Kz);
            if (!c40611pxA0L.A0F()) {
                z = videoChatLink.A0X ? false : true;
            }
            c208259ufA00.A0E = z;
            C186868qk.A00(c208259ufA00, c176308Kz);
        }
    }

    public static final void A05(C176308Kz c176308Kz) {
        if (C8r3.A0S(c176308Kz)) {
            C208259uf c208259ufA00 = A00(c176308Kz);
            if (C8r3.A0L(c176308Kz).A0E()) {
                C273418w.A0G(c176308Kz.A06);
            }
            c208259ufA00.A0C = false;
            C186868qk.A00(c208259ufA00, c176308Kz);
        }
    }

    private final boolean A06() {
        C40611px c40611pxA0L = C8r3.A0L(this);
        if (c40611pxA0L.A0I() || c40611pxA0L.A01 == null) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        VideoChatLink videoChatLink = c40611pxA0L.A01;
        if (videoChatLink != null) {
            return videoChatLink.A0d && C18N.A1X(interfaceC90164IoA08, 2342156042873412015L);
        }
        throw AnonymousClass001.A0O();
    }

    private final boolean A07() {
        C40611px c40611pxA0L = C8r3.A0L(this);
        if (c40611pxA0L.A0I() || c40611pxA0L.A01 == null) {
            return false;
        }
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        VideoChatLink videoChatLink = c40611pxA0L.A01;
        if (videoChatLink != null) {
            return videoChatLink.A0c && C18N.A1X(interfaceC90164IoA08, 2342156042873412015L);
        }
        throw AnonymousClass001.A0O();
    }
}
