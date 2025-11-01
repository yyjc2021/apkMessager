package p000X;

import com.facebook.omnistore.OmnistoreIOException;
import com.facebook.omnistore.UsingInvalidatedCollectionError;
import com.facebook.omnistore.module.OmnistoreComponent;
import com.facebook.omnistore.util.DeviceIdUtil;

/* renamed from: X.2nS */
/* loaded from: classes2.dex */
public final class C59742nS {
    public final C58632jz A00 = (C58632jz) C272118f.A01(16841);
    public final C02S A01 = (C02S) C272118f.A01(131140);

    public void A00(OmnistoreComponent omnistoreComponent, StringBuilder sb) {
        C59612nA c59612nAA00;
        if (!DeviceIdUtil.isSupportedApp("256002347743983")) {
            sb.append("Attempted to open an Omnistore Component on unsupported app: ");
            AnonymousClass001.A1H(sb, omnistoreComponent.getClass());
            C18960nH.A0O("QuickPerformanceLoggerImpl", "Attempted to open an Omnistore Component on unsupported app: %s", omnistoreComponent);
            return;
        }
        C58712kA c58712kA = (C58712kA) C272118f.A01(16850);
        synchronized (c58712kA) {
            if (!c58712kA.A02.contains(omnistoreComponent)) {
                throw AnonymousClass001.A0T("Tried to init an unregistered component");
            }
            C1BN.A0B();
            c59612nAA00 = C58712kA.A00(omnistoreComponent, c58712kA);
        }
        C58632jz c58632jz = this.A00;
        synchronized (c58632jz) {
            try {
                try {
                    c59612nAA00.CIG(c58632jz);
                } catch (OmnistoreIOException e) {
                    sb.append("Omnistore IO Error while opening collection ");
                    AnonymousClass001.A1H(sb, omnistoreComponent.getClass());
                    sb.append(e.getStackTrace());
                    C18960nH.A0K("QuickPerformanceLoggerImpl", "Omnistore IO Error while opening collection %s", e, omnistoreComponent);
                }
            } catch (C79523ml | C79533mm | UsingInvalidatedCollectionError e2) {
                sb.append("Failed to open omnistore while trying to get collection for component: ");
                AnonymousClass001.A1H(sb, omnistoreComponent.getClass());
                sb.append(e2.getStackTrace());
                C18960nH.A0L("QuickPerformanceLoggerImpl", "Failed to open omnistore while trying to get collection for component: %s", e2, omnistoreComponent);
            }
        }
    }
}
