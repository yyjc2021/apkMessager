package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.88c */
/* loaded from: classes5.dex */
public final class C1734688c {
    public PlayerOrigin A00;
    public String A01;
    public String A02;
    public final C6I3 A05;
    public final PlayerOrigin A06;
    public final C82N A07;
    public final String A08;
    public final C273418w A04 = C273318u.A00(66216);
    public final C273418w A03 = C273518x.A00(16422);

    public C1734688c(BTQ btq, C6I3 c6i3, PlayerOrigin playerOrigin, String str) {
        final C88d c88d;
        this.A08 = str;
        this.A06 = playerOrigin;
        this.A05 = c6i3;
        this.A00 = playerOrigin;
        this.A01 = "";
        this.A02 = "";
        C88d[] c88dArrValues = C88d.values();
        int length = c88dArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                c88d = null;
                break;
            }
            c88d = c88dArrValues[i];
            if (C24750yX.areEqual(c88d.key, str)) {
                break;
            } else {
                i++;
            }
        }
        C82N c82nA00 = null;
        if (c88d == null) {
            this.A01 = AbstractC10760Rg.A0k("No registered player product found based on ", str, " in ProductRegistry.kt.");
            this.A02 = "PlayerProductNotRegistered";
            this.A07 = null;
        } else {
            if (!(c88d.key.equals("playback_default"))) {
                this.A01 = AbstractC10760Rg.A0k("Player profile with productKey: [", str, "] is not supported.");
                this.A02 = "PlayerProductNotSupported";
            } else {
                if (!str.equals("playback_default")) {
                    throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
                }
                c82nA00 = AbstractC1734788e.A00(btq);
            }
            this.A07 = c82nA00;
            this.A01 = AbstractC10760Rg.A0k("FB4a Groot profile with productKey: [", str, "] is not supported.");
            this.A02 = "PlayerProductNotSupported";
            if (c82nA00 != null && c82nA00.A06) {
                if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36322005846804971L)) {
                    this.A00 = new PlayerOrigin(playerOrigin.A00, c88d.subOrigin);
                }
            }
        }
        ((Executor) this.A03.A00.get()).execute(new Runnable() { // from class: X.88h
            public static final String __redex_internal_original_name = "PlayerProfileInstanceConfiguration$1";

            @Override // java.lang.Runnable
            public final void run() {
                C88d c88d2;
                C1734688c c1734688c = this;
                C82N c82n = c1734688c.A07;
                if (c82n != null && c82n.A06 && (c88d2 = c88d) != null) {
                    PlayerOrigin playerOrigin2 = c1734688c.A06;
                    String str2 = playerOrigin2.A01;
                    if (str2 == null) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(c1734688c.A01);
                        sbA0k.append("PlayerOrigin: [");
                        sbA0k.append(playerOrigin2);
                        c1734688c.A01 = AnonymousClass001.A0e("] subOrigin cannot be null. ", sbA0k);
                        c1734688c.A02 = AbstractC10760Rg.A0Z(c1734688c.A02, "PlayerProductNullSuborigin.");
                    }
                    String[] strArr = c88d2.entryPoints;
                    ArrayList arrayListA0u = AnonymousClass001.A0u(strArr.length);
                    for (String str3 : strArr) {
                        arrayListA0u.add(C24750yX.A04(str3));
                    }
                    String str4 = playerOrigin2.A00;
                    if (!arrayListA0u.contains(C24750yX.A04(str4))) {
                        c1734688c.A01 = AbstractC10760Rg.A0x(c1734688c.A01, "PlayerOrigin: [", str4, "] does not match any product entrypoint in ProductRegistry.kt. ");
                        c1734688c.A02 = AbstractC10760Rg.A0Z(c1734688c.A02, "PlayerProductNoMatchingEntryPoint.");
                    }
                    if (!AbstractC18140lj.A0c(c88d2.subOrigin, str2, true)) {
                        c1734688c.A01 = AbstractC10760Rg.A0x(c1734688c.A01, "Player subOrigin: [", str2, "] does not match any registered product subOrigin in ProductRegistry.kt. ");
                        c1734688c.A02 = AbstractC10760Rg.A0Z(c1734688c.A02, "PlayerProductNoMatchingSuborigin.");
                    }
                    String str5 = c88d2.playerFormat;
                    C6I3 c6i32 = c1734688c.A05;
                    if (!AbstractC18140lj.A0c(str5, c6i32 != null ? c6i32.value : null, true)) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append(c1734688c.A01);
                        sbA0k2.append("Player type/format: [");
                        sbA0k2.append(c6i32);
                        c1734688c.A01 = AnonymousClass001.A0e("] does not match any registered product player format in ProductRegistry.kt. ", sbA0k2);
                        c1734688c.A02 = AbstractC10760Rg.A0Z(c1734688c.A02, "PlayerProductNotMatchingPlayerFormat.");
                    }
                }
                C273418w c273418wA00 = C273518x.A00(131091);
                if (c1734688c.A01.length() > 0) {
                    if (((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).AcD(C1DO.A0A, 36322005848377846L)) {
                        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(c1734688c.A04)).ACl("android_video_playback_fatal_error", 817894363);
                        interfaceC09250JqACl.CxF(AnonymousClass001.A0L(c1734688c.A01));
                        interfaceC09250JqACl.A8c("errorDomain", "VideoPlayerProfileConfig");
                        interfaceC09250JqACl.A8c("productKey", c1734688c.A08);
                        interfaceC09250JqACl.A8c("playerOrigin", c1734688c.A06.toString());
                        interfaceC09250JqACl.A8c("playerOriginOverride", c1734688c.A00.toString());
                        interfaceC09250JqACl.A8c("reason", c1734688c.A02);
                        interfaceC09250JqACl.report();
                    }
                }
            }
        });
    }
}
