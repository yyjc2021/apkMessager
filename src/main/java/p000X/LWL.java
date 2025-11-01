package p000X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LWL extends LWM {

    /* renamed from: $t */
    public final int f2734$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public LWL(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, int i) {
        this.f2734$t = i;
        if (2 - i != 0) {
            this.A01 = interfaceC44543KyP;
            this.A00 = c36624HaZ;
        } else {
            this.A00 = interfaceC44543KyP;
            this.A01 = c36624HaZ;
        }
    }

    @Override // p000X.AbstractC36456HTr, p000X.C49N
    public void AUc(Activity activity) {
        if (2 - this.f2734$t == 0) {
            C24750yX.A0G(activity, 0);
            ((FbFragmentActivity) activity).Co8(this);
        }
    }

    @Override // p000X.C46G
    public void Bo2(Activity activity, Intent intent, int i, int i2) {
        AbstractC62992t9 abstractC62992t9;
        int i3;
        String stringExtra;
        C46854MSz c46854MSz;
        InterfaceC44543KyP interfaceC44543KyP;
        C44871L9k c44871L9k;
        C36624HaZ c36624HaZ;
        C44871L9k c44871L9k2;
        InterfaceC44543KyP interfaceC44543KyP2;
        C36624HaZ c36624HaZ2;
        FbFragmentActivity fbFragmentActivity;
        MT0 mt0;
        FbFragmentActivity fbFragmentActivity2;
        switch (this.f2734$t) {
            case 0:
                C24750yX.A0G(activity, 0);
                if (i == 41261) {
                    if ((activity instanceof FbFragmentActivity) && (fbFragmentActivity = (FbFragmentActivity) activity) != null) {
                        fbFragmentActivity.Co8(this);
                    }
                    Bundle extras = intent != null ? intent.getExtras() : null;
                    if (i2 != -1) {
                        if (i2 == 0 && (interfaceC44543KyP = (c46854MSz = (C46854MSz) this.A00).A02) != null) {
                            c44871L9k = new C44871L9k(C24750yX.A07(c46854MSz.A00));
                            c36624HaZ = c46854MSz.A01;
                            AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
                            break;
                        }
                    } else if (extras != null) {
                        C48061Msv c48061Msv = (C48061Msv) this.A01;
                        LinkedHashMap linkedHashMapA10 = C18N.A10();
                        LinkedHashMap linkedHashMapA102 = C18N.A10();
                        C48061Msv.A00(extras, MHS.A03.type, "front_file_path", "front_authenticity_upload_medium", linkedHashMapA10, linkedHashMapA102);
                        C48061Msv.A00(extras, MHS.A02.type, "back_file_path", "back_authenticity_upload_medium", linkedHashMapA10, linkedHashMapA102);
                        LinkedHashMap linkedHashMapA103 = AbstractC36438HSt.A10(linkedHashMapA10);
                        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
                        while (itA10.hasNext()) {
                            Map.Entry entryA0z = AbstractC44810L6p.A0z(itA10);
                            Object key = entryA0z.getKey();
                            C44899LBa c44899LBa = C44899LBa.A01;
                            AbstractC93734aB.A1S(AbstractC44900LBb.A00(AbstractC93734aB.A0F(AnonymousClass001.A0i(entryA0z))), key, linkedHashMapA103);
                        }
                        c44871L9k2 = new C44871L9k(AbstractC16250gj.A1H(c48061Msv.A00, linkedHashMapA103, linkedHashMapA102));
                        interfaceC44543KyP2 = c48061Msv.A02;
                        c36624HaZ2 = c48061Msv.A01;
                        AbstractC36680HbT.A00(c36624HaZ2, c44871L9k2, interfaceC44543KyP2);
                        break;
                    }
                }
                break;
            case 1:
                C24750yX.A0G(activity, 0);
                if (i == 42592) {
                    if ((activity instanceof FbFragmentActivity) && (fbFragmentActivity2 = (FbFragmentActivity) activity) != null) {
                        fbFragmentActivity2.Co8(this);
                    }
                    Bundle extras2 = intent != null ? intent.getExtras() : null;
                    if (i2 != -1) {
                        if (i2 == 0 && (interfaceC44543KyP = (mt0 = (MT0) this.A00).A02) != null) {
                            c44871L9k = new C44871L9k(C24750yX.A07(mt0.A00));
                            c36624HaZ = mt0.A01;
                            AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
                            break;
                        }
                    } else if (extras2 != null) {
                        MT1 mt1 = (MT1) this.A01;
                        String string = extras2.getString("result_video_path");
                        String string2 = extras2.getString("result_photo_path");
                        HashMap mapA0w = AnonymousClass001.A0w();
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        if (string2 != null) {
                            mapA0w.put("selfie_photo", string2);
                            mapA0w2.put("selfie_photo", "SELFIE_PHOTO_NATIVE");
                        }
                        if (string != null) {
                            mapA0w.put("selfie_video", string);
                            mapA0w2.put("selfie_video", "SELFIE_VIDEO_NATIVE");
                        }
                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(C03S.A00(mapA0w.size()));
                        Iterator itA102 = AnonymousClass001.A10(mapA0w);
                        while (itA102.hasNext()) {
                            Map.Entry entryA0z2 = AbstractC44810L6p.A0z(itA102);
                            Object key2 = entryA0z2.getKey();
                            C44899LBa c44899LBa2 = C44899LBa.A01;
                            AbstractC93734aB.A1S(AbstractC44900LBb.A00(AbstractC93734aB.A0F(AnonymousClass001.A0i(entryA0z2))), key2, linkedHashMapA0s);
                        }
                        c44871L9k2 = new C44871L9k(AbstractC16250gj.A1H(mt1.A00, linkedHashMapA0s, mapA0w2));
                        interfaceC44543KyP2 = mt1.A02;
                        c36624HaZ2 = mt1.A01;
                        AbstractC36680HbT.A00(c36624HaZ2, c44871L9k2, interfaceC44543KyP2);
                        break;
                    }
                }
                break;
            case 2:
                C24750yX.A0G(activity, 0);
                if (i == 2885) {
                    Uri uriA04 = null;
                    if (intent != null && (stringExtra = intent.getStringExtra("KEY_URL")) != null && !AbstractC18130li.A0Q(stringExtra)) {
                        try {
                            uriA04 = C0C4.A04(stringExtra);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                    String string3 = (i2 != -1 || uriA04 == null) ? "" : uriA04.toString();
                    C24750yX.A0F(string3);
                    AbstractC44810L6p.A1H(AbstractC44812L6r.A0w(string3), (InterfaceC44543KyP) this.A00, this.A01);
                    ((FbFragmentActivity) activity).Co8(this);
                    break;
                }
                break;
            case 3:
                if (i == 2022) {
                    ECF.A1Z(this.A01, NDT.A01(false));
                    break;
                }
                break;
            case 4:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                i3 = 10001;
                ECG.A1S(abstractC62992t9, AnonymousClass001.A1P(i, i3));
                break;
            case 5:
                ((NvZ) this.A00).A08.A01(intent, (FbUserSession) this.A01, i, i2);
                break;
            case 6:
                abstractC62992t9 = (AbstractC62992t9) this.A01;
                i3 = 10003;
                ECG.A1S(abstractC62992t9, AnonymousClass001.A1P(i, i3));
                break;
            default:
                c44871L9k2 = AbstractC44812L6r.A0v();
                interfaceC44543KyP2 = (InterfaceC44543KyP) this.A01;
                c36624HaZ2 = (C36624HaZ) this.A00;
                AbstractC36680HbT.A00(c36624HaZ2, c44871L9k2, interfaceC44543KyP2);
                break;
        }
    }

    public LWL(Object obj, Object obj2, int i) {
        this.f2734$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }
}
