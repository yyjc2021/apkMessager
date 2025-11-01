package p000X;

import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.perf.event.PerformanceLoggingEvent;
import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.6tN */
/* loaded from: classes4.dex */
public final class C146926tN implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final C146326sO A02;

    public C146926tN(C146916tM c146916tM) {
        C146326sO c146326sO = c146916tM.A00;
        if (c146326sO == null) {
            Preconditions.checkNotNull(c146326sO);
            throw C0RU.createAndThrow();
        }
        this.A02 = c146326sO;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C1516873v.class, C1516973w.class, C1517073x.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "ExpressionTrayPerfLoggerPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        C146326sO c146326sO;
        int iA04;
        int i;
        int i2;
        String str;
        String str2;
        if (composerEvent instanceof C1516973w) {
            if (!this.A01) {
                this.A01 = true;
            }
            C1516973w c1516973w = (C1516973w) composerEvent;
            c146326sO = this.A02;
            iA04 = AbstractC93754aD.A04(c1516973w, c146326sO, 0);
            i = c1516973w.A01;
            i2 = ((PerformanceLoggingEvent) c1516973w).A00;
            Integer num = c1516973w.A00;
            C24750yX.A0G(num, iA04);
            C0M4 c0m4 = c146326sO.A00.A00;
            if (C18N.A0W(c0m4).isMarkerOn(i, i2) && C18N.A0W(c0m4).isMarkerOn(i, i2)) {
                C18N.A0W(c0m4).markerEnd(i, i2, (short) 4);
            }
            C18N.A0W(c0m4).markerStart(i, i2);
            str = "expression_tray_surface";
            switch (num.intValue()) {
                case 0:
                    str2 = "star_tab";
                    break;
                case 1:
                    str2 = "sticker";
                    break;
                case 2:
                    str2 = "gif";
                    break;
                case 3:
                    str2 = "avatar";
                    break;
                case 4:
                    str2 = "emoji";
                    break;
                case 5:
                    str2 = "sticker_search";
                    break;
                case 6:
                    str2 = "gif_search";
                    break;
                case 7:
                    str2 = "avatar_search";
                    break;
                case 8:
                    str2 = "emoji_search";
                    break;
                default:
                    str2 = "unspecified";
                    break;
            }
        } else {
            if (composerEvent instanceof C1517073x) {
                if (!this.A01) {
                    this.A01 = true;
                }
                C1517073x c1517073x = (C1517073x) composerEvent;
                C146326sO c146326sO2 = this.A02;
                AbstractC93754aD.A1K(c1517073x, c146326sO2);
                int i3 = c1517073x.A01;
                int i4 = ((PerformanceLoggingEvent) c1517073x).A00;
                short s = c1517073x.A00 ? (short) 4 : (short) 2;
                C0M4 c0m42 = c146326sO2.A00.A00;
                if (C18N.A0W(c0m42).isMarkerOn(i3, i4)) {
                    C18N.A0W(c0m42).markerEnd(i3, i4, s);
                    return;
                }
                return;
            }
            if (!(composerEvent instanceof C1516873v)) {
                return;
            }
            if (!this.A01) {
                this.A01 = true;
            }
            C1516873v c1516873v = (C1516873v) composerEvent;
            c146326sO = this.A02;
            iA04 = AbstractC93754aD.A04(c1516873v, c146326sO, 0);
            i = ((PerformanceLoggingEvent) c1516873v).A01;
            i2 = ((PerformanceLoggingEvent) c1516873v).A00;
            str = c1516873v.A00;
            str2 = c1516873v.A01;
        }
        C18O.A1L(str, iA04, str2);
        C0M4 c0m43 = c146326sO.A00.A00;
        if (C18N.A0W(c0m43).isMarkerOn(i, i2)) {
            C18N.A0W(c0m43).markerAnnotate(i, i2, str, str2);
        }
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
