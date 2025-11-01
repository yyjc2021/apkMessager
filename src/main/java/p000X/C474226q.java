package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rti.mqtt.protocol.messages.SubscribeTopic;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.26q */
/* loaded from: classes2.dex */
public final class C474226q implements InterfaceC89244Ed {
    @Override // p000X.InterfaceC89244Ed
    public ImmutableMap get() {
        SubscribeTopic subscribeTopic;
        C26O c26o;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36313922718015436L)) {
            if (mobileConfigUnsafeContext.Ac4(2342156931931643851L)) {
                subscribeTopic = new SubscribeTopic("/rtc_ringback", 0);
                c26o = C26O.A03;
            } else {
                subscribeTopic = new SubscribeTopic("/rtc_ringback", 0);
                c26o = C26O.A02;
            }
            builder.put(subscribeTopic, c26o);
        }
        ImmutableMap immutableMapBuild = builder.build();
        C24750yX.A0C(immutableMapBuild);
        return immutableMapBuild;
    }
}
