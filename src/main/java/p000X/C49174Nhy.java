package p000X;

import android.os.Bundle;
import com.facebook.android.instantexperiences.autofill.model.AddressAutofillData;
import com.facebook.android.instantexperiences.autofill.model.NameAutofillData;
import com.facebook.android.instantexperiences.autofill.model.TelephoneAutofillData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessextension.core.BusinessExtensionParameters;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCall;
import com.facebook.businessextension.jscalls.RequestAutofillJSBridgeCallData;
import com.facebook.graphservice.tree.TreeJNI;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: X.Nhy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49174Nhy implements InterfaceC36326HOb {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ LVR A01;
    public final /* synthetic */ RequestAutofillJSBridgeCall A02;

    public C49174Nhy(FbUserSession fbUserSession, LVR lvr, RequestAutofillJSBridgeCall requestAutofillJSBridgeCall) {
        this.A01 = lvr;
        this.A02 = requestAutofillJSBridgeCall;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC36326HOb
    public void C4I() {
        AbstractC48424N4m.A01(this.A02, C0RG.A0J);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    @Override // p000X.InterfaceC36326HOb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CXk(C58462jc c58462jc) throws JSONException {
        boolean z;
        N3V n3v;
        ArrayList arrayListA00;
        if (c58462jc != null) {
            TreeJNI treeJNIA0L = c58462jc.A0L(-1097141669, C58462jc.class, -2077838088);
            Preconditions.checkNotNull(treeJNIA0L);
            if (!treeJNIA0L.getBooleanValue(126941351)) {
                AbstractC48424N4m.A01(this.A02, C0RG.A0K);
            }
        }
        LVR lvr = this.A01;
        RequestAutofillJSBridgeCall requestAutofillJSBridgeCall = this.A02;
        BusinessExtensionParameters businessExtensionParametersA00 = AbstractC47098McG.A00();
        RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
        String str = requestAutofillJSBridgeCallData == null ? null : requestAutofillJSBridgeCallData.A01;
        RequestAutofillJSBridgeCallData requestAutofillJSBridgeCallData2 = (RequestAutofillJSBridgeCallData) requestAutofillJSBridgeCall.A04("requestAutofillData");
        LinkedHashSet linkedHashSet = requestAutofillJSBridgeCallData2 == null ? null : requestAutofillJSBridgeCallData2.A03;
        String strAdQ = requestAutofillJSBridgeCall.AdQ();
        if (str == null || linkedHashSet == null || strAdQ == null) {
            C18N.A0I(lvr.A06).DBI("RequestAutofillJSBridgeCallHandler", "Request autofill call is invalid");
            return;
        }
        new C50302OKx(EnumC46647MJd.A06, linkedHashSet);
        lvr.A03 = requestAutofillJSBridgeCall;
        Bundle bundle = requestAutofillJSBridgeCall.A01;
        Integer numA00 = bundle == null ? C0RG.A0Y : AbstractC47083Mc1.A00(bundle);
        C48086MtO c48086MtO = lvr.A00;
        if (!C18N.A1X(C1CO.A08(), 36313871178342272L) || numA00 == null) {
            z = false;
        } else {
            z = true;
            if (numA00 != C0RG.A0N) {
            }
        }
        SettableFuture settableFutureA0f = C18N.A0f();
        c48086MtO.A03.execute(new OA0(c48086MtO, new C48992Ned(settableFutureA0f, str)));
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Set set = NameAutofillData.A00;
        if (AbstractC12100Xa.A15(set, str)) {
            n3v = c48086MtO.A01;
            arrayListA00 = n3v.A02();
        } else if (AbstractC12100Xa.A15(TelephoneAutofillData.A01, str)) {
            n3v = c48086MtO.A01;
            arrayListA00 = n3v.A03();
        } else {
            boolean zContains = AddressAutofillData.A00.contains(str);
            n3v = c48086MtO.A01;
            arrayListA00 = zContains ? n3v.A00() : n3v.A01();
        }
        arrayListA0t.addAll(arrayListA00);
        C1FJ c1fj = new C1FJ(arrayListA0t);
        C1E6.A0C(lvr.A07, new C49934O4t(lvr, requestAutofillJSBridgeCall, linkedHashSet, businessExtensionParametersA00, strAdQ, 0), C2AA.A02(new L7T((Function1) new L9C(linkedHashSet, 29), 0), C1E6.A00((z && AbstractC12100Xa.A15(set, str) && !n3v.A02().isEmpty()) ? C24750yX.A07(c1fj) : AbstractC16250gj.A1H(settableFutureA0f, c1fj)), c48086MtO.A02));
    }
}
