package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.dialtone.whitelist.DialtoneWhitelistRegexes;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.HzJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37869HzJ extends C37852Hyr implements InterfaceC76143eZ {
    public Uri A00;
    public InterfaceC90384Js A01;
    public C40150J2o A02;
    public AbstractC90794Lp A03;
    public C0M4 A04;
    public InterfaceC76673fl A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    private String A00() {
        CallerContext callerContext = (CallerContext) ((K5N) this).A07;
        String str = callerContext.A04;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        return (str.equals(XplatRemoteAsset.UNKNOWN) && (str = callerContext.A02) == null) ? XplatRemoteAsset.UNKNOWN : str;
    }

    private boolean A01() {
        CallerContext callerContext = (CallerContext) ((K5N) this).A07;
        AbstractC90794Lp abstractC90794Lp = this.A03;
        if (abstractC90794Lp.A0X(this.A00, callerContext, this.A02) || abstractC90794Lp.A0W(this.A00, callerContext)) {
            return true;
        }
        return abstractC90794Lp.A0Y(this.A00, callerContext, A00());
    }

    private boolean A02() {
        return this.A03.A0U() && !A01();
    }

    @Override // p000X.C37852Hyr, p000X.AbstractC37853Hys, p000X.K5N
    public C4AG A0E() {
        EnumC36520HWx enumC36520HWx;
        return (!A02() || (AbstractC93734aB.A0t(((C41801sJ) this.A03).A0B).A06("video_screencap") && ((enumC36520HWx = this.A02.A00) == EnumC36520HWx.VIDEO || enumC36520HWx == EnumC36520HWx.VIDEO_PREVIEW))) ? super.A0E() : (C4AG) this.A01.get();
    }

    @Override // p000X.C37852Hyr, p000X.K5N
    public boolean A0I() {
        if (!A02()) {
            return super.A0I();
        }
        this.A03.A0J(this.A02.A00);
        return true;
    }

    @Override // p000X.C37852Hyr, p000X.K5N
    public boolean A0J() {
        EnumC36520HWx enumC36520HWx;
        if (!this.A06 || (enumC36520HWx = this.A02.A00) == EnumC36520HWx.LINK || enumC36520HWx == EnumC36520HWx.MESSENGER_DAY) {
            return false;
        }
        return A02() || super.A0J();
    }

    public void A0O(Uri uri, C08060Dl c08060Dl, InterfaceC90384Js interfaceC90384Js, InterfaceC90384Js interfaceC90384Js2, Object obj, String str) {
        super.A0M(null, c08060Dl, interfaceC90384Js, obj, str);
        this.A00 = uri;
        this.A07 = false;
        this.A08 = false;
        this.A01 = interfaceC90384Js2;
        this.A06 = true;
        EnumC36520HWx enumC36520HWx = EnumC36520HWx.PHOTO;
        if (AbstractC93724aA.A00(554).equals(uri.getPath())) {
            enumC36520HWx = EnumC36520HWx.LINK;
        } else {
            AbstractC90794Lp abstractC90794Lp = this.A03;
            String strA00 = A00();
            C41801sJ c41801sJ = (C41801sJ) abstractC90794Lp;
            AbstractC93744aC.A17(c41801sJ.A04);
            if (C41821sL.A00(strA00, ((DialtoneWhitelistRegexes) c41801sJ.A07.A00.get()).A01(EnumC39934IxH.A04))) {
                enumC36520HWx = EnumC36520HWx.VIDEO;
            }
        }
        String strA002 = A00();
        C40150J2o c40150J2o = new C40150J2o();
        c40150J2o.A01 = strA002;
        c40150J2o.A00 = enumC36520HWx;
        this.A02 = c40150J2o;
        if (A01()) {
            return;
        }
        String strA003 = A00();
        if (strA003.equals(AbstractC93724aA.A00(76)) || strA003.equals(AbstractC93724aA.A00(1527)) || strA003.equals(AbstractC93724aA.A00(1126))) {
            return;
        }
        this.A08 = true;
        AbstractC90794Lp abstractC90794Lp2 = this.A03;
        C40150J2o c40150J2o2 = this.A02;
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(((C41801sJ) abstractC90794Lp2).A04);
        C37065Hhy c37065Hhy = new C37065Hhy();
        c37065Hhy.A01 = AbstractC36435HSq.A0U();
        c37065Hhy.A02 = fbUserSessionA0N;
        c37065Hhy.A04 = abstractC90794Lp2;
        c37065Hhy.A03 = c40150J2o2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0G(c37065Hhy);
        String string = enumC36520HWx.toString();
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(this.A04), C18M.A00(534));
        if (c62112rgA0A.isSampled()) {
            try {
                AbstractC90794Lp abstractC90794Lp3 = this.A03;
                c62112rgA0A.A7f("carrier_id", abstractC90794Lp3.A0E());
                c62112rgA0A.A7f("event_location", string);
                c62112rgA0A.A7f("extra", AnonymousClass001.A15().put("product", AbstractC93734aB.A0t(((C41801sJ) abstractC90794Lp3).A0B).A06("autoflex_banner") ? "autoflex" : "flex").put("controller", "drawee").toString());
                c62112rgA0A.A5N("is_in_free_mode", Boolean.valueOf(abstractC90794Lp3.A0R()));
                c62112rgA0A.Beo();
            } catch (JSONException unused) {
            }
        }
    }

    @Override // p000X.K5N, p000X.InterfaceC44505Kxn
    public void Bpd() {
        this.A07 = true;
        boolean zA02 = A02();
        AbstractC90794Lp abstractC90794Lp = this.A03;
        if (zA02) {
            abstractC90794Lp.A0K(this);
        } else if (abstractC90794Lp.A0R() && A01() && this.A08) {
            this.A08 = false;
            A0G(null);
        }
        super.Bpd();
    }

    @Override // p000X.K5N, p000X.InterfaceC44505Kxn
    public void C0D() {
        this.A07 = false;
        this.A03.A0L(this);
        super.C0D();
    }

    @Override // p000X.InterfaceC76143eZ
    public void onAfterDialtoneStateChanged(boolean z, Context context) {
        if (z) {
            return;
        }
        release();
        if (this.A07) {
            A0F();
            this.A08 = false;
            A0G(null);
        }
    }

    @Override // p000X.InterfaceC76143eZ
    public void onBeforeDialtoneStateChanged(boolean z) {
    }
}
