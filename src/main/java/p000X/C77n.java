package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaginginblue.mtv.threadview.initparams.MibThreadInitParamsMetadata;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.77n, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C77n implements InterfaceC30531Og {
    public final FbUserSession A00;
    public final HeterogeneousMap A01;
    public final C143636nW A02;

    @NeverInline
    public C77n(FbUserSession fbUserSession, C143946o1 c143946o1, HeterogeneousMap heterogeneousMap) {
        C18Q.A0W(fbUserSession, heterogeneousMap, c143946o1);
        this.A00 = fbUserSession;
        this.A01 = heterogeneousMap;
        this.A02 = c143946o1.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0091  */
    @Override // p000X.InterfaceC30531Og
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C143616nU c143616nU;
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnVisible")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible")) {
                throw C18P.A0c(str);
            }
            C143636nW c143636nW = this.A02;
            c143636nW.A09.set(true);
            c143636nW.A0B.set(c143636nW.A0A.getAndSet(null));
            return;
        }
        C143636nW c143636nW2 = this.A02;
        FbUserSession fbUserSession = this.A00;
        c143636nW2.A09.set(false);
        c143636nW2.A06.DGj(c143636nW2.A03);
        AtomicReference atomicReference = c143636nW2.A0B;
        String str2 = (String) atomicReference.getAndSet(null);
        InterfaceC22283Aj3 interfaceC22283Aj3 = c143636nW2.A05;
        interfaceC22283Aj3.Bgb("mailbox_broadcast_seen_state_handler_on_resume", str2);
        if (!((MobileConfigUnsafeContext) c143636nW2.A04).Ac4(36322899199741442L)) {
            if (str2 == null) {
                interfaceC22283Aj3.Bfc(false, "lastMessageCurrentlyRenderedOnScreen is null");
            }
            c143616nU = (C143616nU) C272118f.A01(99910);
            MibThreadInitParamsMetadata mibThreadInitParamsMetadata = (MibThreadInitParamsMetadata) this.A01.A00(MibThreadInitParamsMetadata.A0Q);
            String str3 = mibThreadInitParamsMetadata == null ? mibThreadInitParamsMetadata.A06 : null;
            if (c143616nU.A00 != null) {
                c143616nU.Bfc(false, "duplicate_instance");
            }
            int iA03 = AbstractC08010Dg.A01.A03();
            Integer numValueOf = Integer.valueOf(iA03);
            C0M4 c0m4 = c143616nU.A01.A00;
            ((QuickPerformanceLogger) c0m4.get()).markerStart(1072640337, iA03);
            ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(1072640337, iA03, "entry_point", str3);
            c143616nU.A00 = numValueOf;
        }
        str2 = (String) atomicReference.getAndSet(null);
        C143636nW.A00(fbUserSession, c143636nW2, str2);
        c143616nU = (C143616nU) C272118f.A01(99910);
        MibThreadInitParamsMetadata mibThreadInitParamsMetadata2 = (MibThreadInitParamsMetadata) this.A01.A00(MibThreadInitParamsMetadata.A0Q);
        if (mibThreadInitParamsMetadata2 == null) {
        }
        if (c143616nU.A00 != null) {
        }
        int iA032 = AbstractC08010Dg.A01.A03();
        Integer numValueOf2 = Integer.valueOf(iA032);
        C0M4 c0m42 = c143616nU.A01.A00;
        ((QuickPerformanceLogger) c0m42.get()).markerStart(1072640337, iA032);
        ((QuickPerformanceLogger) c0m42.get()).markerAnnotate(1072640337, iA032, "entry_point", str3);
        c143616nU.A00 = numValueOf2;
    }
}
