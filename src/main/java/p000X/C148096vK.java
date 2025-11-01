package p000X;

import android.os.Build;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.permission.event.LaunchPermissionSettingsEvent;
import com.facebook.xapp.messaging.composer.permission.event.NeedsPermissionsEvent;
import com.facebook.xapp.messaging.composer.permission.event.RequestPermissionsEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.6vK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148096vK implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final InterfaceC165107nL A02;
    public final L77 A03;

    public C148096vK(C148006vB c148006vB) {
        this.A03 = c148006vB.A01;
        InterfaceC165107nL interfaceC165107nL = c148006vB.A00;
        if (interfaceC165107nL == null) {
            Preconditions.checkNotNull(interfaceC165107nL);
            throw C0RU.createAndThrow();
        }
        this.A02 = interfaceC165107nL;
        this.A00 = null;
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(LaunchPermissionSettingsEvent.class, RequestPermissionsEvent.class, NeedsPermissionsEvent.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "PermissionsPlugin";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
        if (composerEvent instanceof NeedsPermissionsEvent) {
            if (!this.A01) {
                this.A01 = true;
            }
            NeedsPermissionsEvent needsPermissionsEvent = (NeedsPermissionsEvent) composerEvent;
            InterfaceC165107nL interfaceC165107nL = this.A02;
            C24750yX.A0G(c137236bs, 0);
            C18Q.A0W(interfaceC1518978u, needsPermissionsEvent, interfaceC165107nL);
            InterfaceC165457nz interfaceC165457nz = (InterfaceC165457nz) interfaceC1518978u.AW9(needsPermissionsEvent.B5F());
            ImmutableList immutableListBAZ = (Build.VERSION.SDK_INT < 33 || c137236bs.A00.getApplicationInfo().targetSdkVersion < 33) ? interfaceC165457nz.BAZ() : interfaceC165457nz.BAa();
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableListBAZ.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!interfaceC165107nL.BRh((String) next)) {
                    builder.add(next);
                }
            }
            ImmutableList immutableListA01 = C1C4.A01(builder);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            Iterator<E> it2 = immutableListBAZ.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (interfaceC165107nL.BRh((String) next2)) {
                    builder2.add(next2);
                }
            }
            ImmutableList immutableListA012 = C1C4.A01(builder2);
            if (immutableListA01.equals(interfaceC165457nz.B0g()) && immutableListA012.equals(interfaceC165457nz.AqT())) {
                return;
            }
            interfaceC1518978u.Cvj(interfaceC165457nz.Anq().DIk(interfaceC165457nz, immutableListA01, immutableListA012));
            return;
        }
        if (!(composerEvent instanceof RequestPermissionsEvent)) {
            if (composerEvent instanceof LaunchPermissionSettingsEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                L77 l77 = this.A03;
                if (l77 != null) {
                    l77.A02();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        RequestPermissionsEvent requestPermissionsEvent = (RequestPermissionsEvent) composerEvent;
        InterfaceC165107nL interfaceC165107nL2 = this.A02;
        C24750yX.A0G(c137236bs, 0);
        C18P.A1I(interfaceC1518978u, requestPermissionsEvent);
        C24750yX.A0G(interfaceC165107nL2, 3);
        Class cls = requestPermissionsEvent.A00;
        InterfaceC165457nz interfaceC165457nz2 = (InterfaceC165457nz) interfaceC1518978u.AW9(cls);
        ImmutableList immutableListB0g = interfaceC165457nz2.B0g();
        if (immutableListB0g.isEmpty()) {
            return;
        }
        int size = immutableListB0g.size();
        String[] strArr = new String[size];
        for (int i = 0; i < size; i++) {
            strArr[i] = AbstractC93744aC.A0g(immutableListB0g, i);
        }
        ImmutableList immutableListAqT = interfaceC165457nz2.AqT();
        InterfaceC44533KyF c92t = new C92T(c137236bs, cls, 3);
        if ((!AbstractC061004r.A0I("android.permission.READ_MEDIA_IMAGES", strArr) && !AbstractC061004r.A0I("android.permission.READ_MEDIA_VIDEO", strArr)) || !immutableListAqT.contains(AbstractC22351AkC.A00(0))) {
            interfaceC165107nL2.AHf(c92t, strArr);
            return;
        }
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 0;
        c6f3.A01 = 0;
        interfaceC165107nL2.AHe(new RequestPermissionsConfig(c6f3), c92t, strArr);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
