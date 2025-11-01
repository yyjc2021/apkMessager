package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.montage.composer.model.CameraPreviewConfig;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.JrZ */
/* loaded from: classes8.dex */
public final class C41910JrZ {
    public Context A00;
    public MediaPickerEnvironment A01;
    public J8Q A02;
    public CameraPreviewConfig A03;
    public C6HV A04;
    public ImmutableMap A05;
    public String A06;
    public Map A07;
    public Map A08;

    public static AbstractC37789HxV A00(C42349K4c c42349K4c) {
        return (AbstractC37789HxV) c42349K4c.A14.A03();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A01(C62082rd c62082rd, C41910JrZ c41910JrZ) {
        J8Q j8q = c41910JrZ.A02;
        if (j8q != null) {
            InterfaceC44639Kzy interfaceC44639Kzy = (InterfaceC44639Kzy) c62082rd;
            int iOrdinal = interfaceC44639Kzy.Adx().ordinal();
            if (iOrdinal == 1) {
                AbstractC37789HxV abstractC37789HxV = (AbstractC37789HxV) c62082rd;
                abstractC37789HxV.A01 = j8q;
                abstractC37789HxV.A1Y();
            } else if (iOrdinal == 0 && interfaceC44639Kzy.Adw() == EnumC131566Hd.A03) {
                ((C37791HxX) c62082rd).A04 = j8q;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A02(C62082rd c62082rd, C41910JrZ c41910JrZ) {
        C6HZ c6hzAdx = ((InterfaceC44639Kzy) c62082rd).Adx();
        int iOrdinal = c6hzAdx.ordinal();
        if (iOrdinal == 1) {
            c41910JrZ.A07.put(c6hzAdx, c62082rd);
        } else if (iOrdinal == 0 || iOrdinal == 2 || iOrdinal == 3) {
            c41910JrZ.A08.put(c6hzAdx, AbstractC93734aB.A1C(c62082rd));
        }
    }

    public final C62082rd A03() {
        return A04(EnumC131566Hd.A03, C6HZ.A02);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C62082rd A04(EnumC131566Hd enumC131566Hd, C6HZ c6hz) {
        Reference reference;
        C62082rd iYw;
        Bundle bundleA0G;
        Preconditions.checkArgument(!C6HZ.A05.equals(c6hz));
        C62082rd c62082rd = (C62082rd) this.A07.get(c6hz);
        if (c62082rd != null || ((reference = (Reference) this.A08.get(c6hz)) != null && (c62082rd = (C62082rd) reference.get()) != null)) {
            return c62082rd;
        }
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A00);
        int iOrdinal = c6hz.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 0) {
                if (enumC131566Hd == EnumC131566Hd.A02) {
                    JTD jtd = C7XX.A00(fbUserSessionA0N).A00.A00;
                    AtomicInteger atomicInteger = C1Y5.A04;
                    atomicInteger.getAndIncrement();
                    C1YE c1ye = jtd.A03;
                    c1ye.A05(AbstractC93724aA.A00(406), "getFbHomebaseFragmentFactory");
                    try {
                        if (JTD.A00(jtd)) {
                            atomicInteger.getAndIncrement();
                            c1ye.A04(AbstractC93724aA.A00(175), "getFbHomebaseFragmentFactory");
                            try {
                                try {
                                    C48249Mxx c48249Mxx = (C48249Mxx) C273418w.A0D(jtd.A02.A01);
                                    C18P.A18(c1ye);
                                    c1ye.A00();
                                    if (c48249Mxx == null || (iYw = c48249Mxx.A00(fbUserSessionA0N, this.A06)) == null) {
                                    }
                                    String str = this.A06;
                                    String strA0b = AnonymousClass001.A0b(this.A04, AnonymousClass001.A0n("entrypoint: "));
                                    if (iYw == null) {
                                        C24750yX.A0G(str, 0);
                                        C3KW.A00(str, "CanvasFactory", "msgr_unification_homebase_load_success", strA0b, null);
                                    } else {
                                        C24750yX.A0G(str, 0);
                                        C3KW.A00(str, "CanvasFactory", "msgr_unification_homebase_load_fail", strA0b, null);
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                        iYw = null;
                        String str2 = this.A06;
                        String strA0b2 = AnonymousClass001.A0b(this.A04, AnonymousClass001.A0n("entrypoint: "));
                        if (iYw == null) {
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                C6HV c6hv = this.A04;
                MediaPickerEnvironment mediaPickerEnvironment = this.A01;
                String str3 = this.A06;
                iYw = new C37791HxX();
                bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("picker_environment", mediaPickerEnvironment);
                bundleA0G.putSerializable("MONTAGE_COMPOSER_ENTRY_POINT_KEY", c6hv);
                bundleA0G.putString("MONTAGE_CREATION_SESSION_ID", str3);
            } else if (iOrdinal == 2) {
                C6HV c6hv2 = this.A04;
                C24750yX.A0G(c6hv2, 0);
                iYw = new C37790HxW();
                AbstractC22362AkN.A19(iYw, "MONTAGE_COMPOSER_ENTRY_POINT_KEY", c6hv2);
            } else {
                if (iOrdinal != 3) {
                    throw AnonymousClass001.A0P(AnonymousClass001.A0Z(c6hz, "Invalid canvas type:", AnonymousClass001.A0k()));
                }
                iYw = new C37788HxU();
            }
            Preconditions.checkNotNull(iYw);
            C62082rd c62082rd2 = iYw;
            A01(c62082rd2, this);
            A02(c62082rd2, this);
            return c62082rd2;
        }
        String str4 = this.A06;
        CameraPreviewConfig cameraPreviewConfig = this.A03;
        ImmutableMap immutableMap = this.A05;
        C24750yX.A0G(cameraPreviewConfig, 1);
        iYw = new IYw();
        bundleA0G = C18N.A0G();
        bundleA0G.putString("MONTAGE_CREATION_SESSION_ID", str4);
        bundleA0G.putParcelable("MONTAGE_CAMERA_PREVIEW_CONFIG", cameraPreviewConfig);
        bundleA0G.putSerializable("MONTAGE_CAMERA_LOGGING_EXTRAS", immutableMap);
        iYw.setArguments(bundleA0G);
        Preconditions.checkNotNull(iYw);
        C62082rd c62082rd22 = iYw;
        A01(c62082rd22, this);
        A02(c62082rd22, this);
        return c62082rd22;
    }

    public ImmutableList A05() {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator itA0u = C18O.A0u(this.A07);
        while (itA0u.hasNext()) {
            builderA0x.add(itA0u.next());
        }
        Iterator itA0u2 = C18O.A0u(this.A08);
        while (itA0u2.hasNext()) {
            Object objA0t = AbstractC36438HSt.A0t(itA0u2);
            if (objA0t != null) {
                builderA0x.add(objA0t);
            }
        }
        return builderA0x.build();
    }
}
