package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToActionSimpleTarget;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

/* renamed from: X.6ZO */
/* loaded from: classes4.dex */
public final class C6ZO implements InterfaceC22006Ae3 {
    public static final C6ZP A09 = new C6ZP();
    public InterfaceC22330Ajr A00;
    public CallToAction A01;
    public final Context A02;
    public final C0X0 A03;
    public final FbUserSession A04;
    public final C6ZN A07;
    public final InterfaceC12750aj A08 = new C187298rX(this, 13);
    public final C273418w A05 = C273318u.A00(115200);
    public final C273418w A06 = C273518x.A00(66024);

    public C6ZO(Context context, C0X0 c0x0, FbUserSession fbUserSession, C6ZN c6zn) {
        this.A04 = fbUserSession;
        this.A02 = context;
        this.A03 = c0x0;
        this.A07 = c6zn;
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01c0  */
    @Override // p000X.InterfaceC22006Ae3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj) throws UnsupportedEncodingException {
        C3jX c3jX;
        ThreadSummary threadSummaryA05;
        EnumC32459FLb enumC32459FLb;
        Uri uri;
        Object[] objArr;
        String str;
        CallToAction callToAction;
        Uri uri2;
        Message message = (Message) obj;
        boolean zA0Q = C24750yX.A0Q(0, message, c209359xQ);
        InterfaceC21882Ac1 interfaceC21882Ac1 = c209359xQ.A01;
        if (interfaceC21882Ac1 != null && !(interfaceC21882Ac1 instanceof InterfaceC22330Ajr)) {
            throw C18N.A0k();
        }
        Bundle bundle = (Bundle) c209359xQ.A00.getParcelable("extra_cta_clicked");
        this.A01 = null;
        if (bundle != null) {
            CallToAction callToAction2 = (CallToAction) bundle.getParcelable("cta");
            this.A01 = callToAction2;
            if (callToAction2 != null) {
                FbUserSession fbUserSession = this.A04;
                if (C1CL.A00(fbUserSession).mIsPageContext && (callToAction = this.A01) != null && (uri2 = callToAction.A00) != null && AbstractC18130li.A0V(String.valueOf(uri2), "tel:", false)) {
                    JOB job = (JOB) C273418w.A0D(this.A05);
                    String str2 = ((FbUserSessionImpl) fbUserSession).A00;
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(job.A00), AbstractC165597oP.A00(223));
                    if (c62112rgA0A.isSampled()) {
                        c62112rgA0A.A7f("event", "page_admin_tap_call_cta");
                        c62112rgA0A.A7f("page_id", str2);
                        c62112rgA0A.A7f(AbstractC165597oP.A00(12), null);
                        c62112rgA0A.A7f(AbstractC165597oP.A00(218), null);
                        c62112rgA0A.Beo();
                    }
                }
            }
        }
        this.A00 = (InterfaceC22330Ajr) interfaceC21882Ac1;
        GJL gjl = new GJL();
        gjl.A01 = this.A03;
        gjl.A05 = message;
        gjl.A04 = new ABQ(this);
        gjl.A0F = message.A2G;
        Fragment fragment = this.A07.A00.A04;
        if (fragment instanceof C6SR) {
            C24750yX.A0K(fragment, "null cannot be cast to non-null type com.facebook.messaging.threadview.xma.NavigationTriggerTracking");
            NavigationTrigger navigationTrigger = ((C6SR) fragment).A0j;
            if (navigationTrigger != null) {
                gjl.A08 = navigationTrigger;
            }
        }
        ThreadKey threadKey = message.A0V;
        if (threadKey != null) {
            gjl.A06 = threadKey;
        }
        CallToAction callToAction3 = this.A01;
        C77873ja c77873ja = callToAction3 != null ? new C77873ja(callToAction3) : new C77873ja();
        if (bundle != null) {
            String string = bundle.getString("click_source");
            EnumC32459FLb[] enumC32459FLbArrValues = EnumC32459FLb.values();
            int length = enumC32459FLbArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    enumC32459FLb = EnumC32459FLb.A0W;
                    break;
                }
                enumC32459FLb = enumC32459FLbArrValues[i];
                if (AbstractC18140lj.A0c(enumC32459FLb.dbValue, string, zA0Q)) {
                    break;
                }
                i++;
            }
            gjl.A03 = enumC32459FLb;
            if (c77873ja.A08 == null) {
                c77873ja.A08 = new CallToActionSimpleTarget(bundle.getString("target_id"));
            }
            String string2 = bundle.getString("device_id");
            if (string2 != null && (uri = c77873ja.A00) != null) {
                String strA03 = C24750yX.A03(uri);
                try {
                    String strA032 = C24750yX.A03(uri);
                    int i2 = 0;
                    String str3 = strA032;
                    for (String strDecode = URLDecoder.decode(strA032, "UTF-8"); !C24750yX.areEqual(str3, strDecode); strDecode = URLDecoder.decode(strA032, "UTF-8")) {
                        i2++;
                        str3 = strDecode;
                    }
                    if (i2 == 0) {
                        strA03 = uri.buildUpon().appendQueryParameter("device_id", string2).build().toString();
                    } else if (i2 == 2) {
                        String strEncode = URLEncoder.encode(URLEncoder.encode(AbstractC10760Rg.A0Z("&device_id=", string2), "UTF-8"), "UTF-8");
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(uri);
                        strA03 = AnonymousClass001.A0e(strEncode, sbA0k);
                    }
                } catch (UnsupportedEncodingException e) {
                    objArr = new Object[]{e};
                    str = "Failed to encode device ID parameter due to unsupported encoding";
                    AbstractC19000nL.A04("CallToActionXMAHandler", str, objArr);
                    c77873ja.A00(strA03);
                    CallToAction callToAction4 = new CallToAction(c77873ja);
                    FbUserSession fbUserSession2 = this.A04;
                    c3jX = callToAction4.A07;
                    if (c3jX != null) {
                        ((C5w7) C273418w.A0D(this.A06)).A0M(this.A02, message, null, null);
                    }
                    threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(fbUserSession2, 16671)).A05(threadKey);
                    if (threadSummaryA05 != null) {
                    }
                    ((C34411GQb) this.A08.get()).A03(fbUserSession2, new CallToActionContextParams(gjl), callToAction4);
                    return zA0Q;
                } catch (IllegalArgumentException e2) {
                    objArr = new Object[]{e2};
                    str = "Failed to encode device ID parameter due to illegal argument";
                    AbstractC19000nL.A04("CallToActionXMAHandler", str, objArr);
                    c77873ja.A00(strA03);
                    CallToAction callToAction42 = new CallToAction(c77873ja);
                    FbUserSession fbUserSession22 = this.A04;
                    c3jX = callToAction42.A07;
                    if (c3jX != null) {
                    }
                    threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(fbUserSession22, 16671)).A05(threadKey);
                    if (threadSummaryA05 != null) {
                    }
                    ((C34411GQb) this.A08.get()).A03(fbUserSession22, new CallToActionContextParams(gjl), callToAction42);
                    return zA0Q;
                }
                c77873ja.A00(strA03);
            }
        }
        CallToAction callToAction422 = new CallToAction(c77873ja);
        FbUserSession fbUserSession222 = this.A04;
        c3jX = callToAction422.A07;
        if (c3jX != null && C3jX.A0D != c3jX && C3jX.A0H != c3jX && C3jX.A0I != c3jX) {
            ((C5w7) C273418w.A0D(this.A06)).A0M(this.A02, message, null, null);
        }
        threadSummaryA05 = ((C36611i3) AbstractC29061Hl.A06(fbUserSession222, 16671)).A05(threadKey);
        if (threadSummaryA05 != null) {
            gjl.A07 = threadSummaryA05;
        }
        ((C34411GQb) this.A08.get()).A03(fbUserSession222, new CallToActionContextParams(gjl), callToAction422);
        return zA0Q;
    }
}
