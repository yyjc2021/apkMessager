package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pushlite.model.PushInfraMetaData;
import dalvik.annotation.optimization.NeverInline;
import java.io.Serializable;
import org.json.JSONException;

/* renamed from: X.2v0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C63922v0 implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f254$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C63922v0(Object obj, Object obj2, int i) {
        this.f254$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        int i;
        switch (this.f254$t) {
            case 0:
                return ((FbUserSessionImpl) C1BN.A08(AbstractC272018e.A08((Context) this.A01, null, 65552))).A01;
            case 1:
                i = 67081;
                break;
            case 2:
                i = 66271;
                break;
            case 3:
                i = 66153;
                break;
            default:
                final FbUserSession fbUserSession = ((C1YP) this.A01).A00;
                final Context context = (Context) this.A00;
                return new InterfaceC162717jF(fbUserSession, context) { // from class: X.5Ie
                    public final C273418w A00;
                    public final C273418w A01;
                    public final C273418w A02;
                    public final C273418w A03;
                    public final Context A04;
                    public final FbUserSession A05;

                    {
                        C24750yX.A0G(fbUserSession, 1);
                        this.A05 = fbUserSession;
                        this.A04 = context;
                        this.A00 = C273518x.A00(66320);
                        this.A01 = C273518x.A00(65750);
                        this.A02 = C273518x.A00(81927);
                        this.A03 = C273518x.A00(131141);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:17:0x006e  */
                    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4  */
                    /* JADX WARN: Removed duplicated region for block: B:24:0x00b9  */
                    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc  */
                    /* JADX WARN: Removed duplicated region for block: B:30:0x00dc  */
                    /* JADX WARN: Removed duplicated region for block: B:36:0x0127  */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x0129  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x0134  */
                    @Override // p000X.InterfaceC162717jF
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CNU(C186398pv c186398pv, C5J5 c5j5) throws JSONException {
                        boolean zAreEqual;
                        String strName;
                        EnumC110885Ia enumC110885Ia;
                        PushInfraMetaData pushInfraMetaData;
                        EnumC110885Ia enumC110885Ia2;
                        Serializable serializableValueOf;
                        Long l;
                        Long l2;
                        EnumC110885Ia enumC110885Ia3;
                        String str = c5j5.A06;
                        C0M4 c0m4 = this.A03.A00;
                        if (c0m4.get() != C02P.A0X || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322074567330354L)) {
                            if (c0m4.get() != C02P.A0j) {
                                if (!C24750yX.areEqual(str, "FBNS")) {
                                    zAreEqual = C24750yX.areEqual(str, "FCM");
                                }
                                C117525fi c117525fi = (C117525fi) this.A00.A00.get();
                                FbUserSession fbUserSession2 = this.A05;
                                Intent intent = new Intent();
                                intent.putExtra("push_content", c186398pv.A01);
                                if (!C24750yX.areEqual(str, "FBNS")) {
                                    enumC110885Ia = EnumC110885Ia.A06;
                                } else {
                                    if (!C24750yX.areEqual(str, "FCM")) {
                                        strName = null;
                                        intent.putExtra("push_source", strName);
                                        intent.putExtra("extra_notification_sender", c5j5.A03);
                                        intent.putExtra("extra_notification_id", c5j5.A05);
                                        intent.putExtra("job_id", c5j5.A04);
                                        intent.putExtra("push_arrived_timestamp", ((C0Js) this.A01.A00.get()).now());
                                        pushInfraMetaData = c5j5.A02;
                                        intent.putExtra("push_infra_meta_data", pushInfraMetaData);
                                        enumC110885Ia2 = C24750yX.areEqual(str, "FBNS") ? EnumC110885Ia.A06 : C24750yX.areEqual(str, "FCM") ? EnumC110885Ia.A04 : null;
                                        serializableValueOf = null;
                                        l2 = null;
                                        serializableValueOf = null;
                                        if (enumC110885Ia2 != null && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322130400594517L)) {
                                            if (pushInfraMetaData == null) {
                                                l = pushInfraMetaData.A02;
                                                l2 = pushInfraMetaData.A04;
                                            } else {
                                                l = null;
                                            }
                                            int iA00 = AbstractC110895Ib.A00(enumC110885Ia2, l, l2);
                                            serializableValueOf = Integer.valueOf(iA00);
                                            enumC110885Ia3 = EnumC110885Ia.A06;
                                            if (enumC110885Ia2 == enumC110885Ia3) {
                                                C110905Ic c110905Ic = (C110905Ic) this.A02.A00.get();
                                                if (pushInfraMetaData == null) {
                                                    pushInfraMetaData = new PushInfraMetaData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                                                }
                                                c110905Ic.A0A(enumC110885Ia3, pushInfraMetaData, iA00);
                                            }
                                        }
                                        intent.putExtra("notif_instance_key", serializableValueOf);
                                        intent.putExtra("notif_priority", c5j5.A00);
                                        intent.putExtra("original_notif_priority", c5j5.A01);
                                        c117525fi.A03(this.A04, intent, fbUserSession2);
                                    }
                                    enumC110885Ia = EnumC110885Ia.A04;
                                }
                                strName = enumC110885Ia.name();
                                intent.putExtra("push_source", strName);
                                intent.putExtra("extra_notification_sender", c5j5.A03);
                                intent.putExtra("extra_notification_id", c5j5.A05);
                                intent.putExtra("job_id", c5j5.A04);
                                intent.putExtra("push_arrived_timestamp", ((C0Js) this.A01.A00.get()).now());
                                pushInfraMetaData = c5j5.A02;
                                intent.putExtra("push_infra_meta_data", pushInfraMetaData);
                                if (C24750yX.areEqual(str, "FBNS")) {
                                }
                                serializableValueOf = null;
                                l2 = null;
                                serializableValueOf = null;
                                if (enumC110885Ia2 != null) {
                                    if (pushInfraMetaData == null) {
                                    }
                                    int iA002 = AbstractC110895Ib.A00(enumC110885Ia2, l, l2);
                                    serializableValueOf = Integer.valueOf(iA002);
                                    enumC110885Ia3 = EnumC110885Ia.A06;
                                    if (enumC110885Ia2 == enumC110885Ia3) {
                                    }
                                }
                                intent.putExtra("notif_instance_key", serializableValueOf);
                                intent.putExtra("notif_priority", c5j5.A00);
                                intent.putExtra("original_notif_priority", c5j5.A01);
                                c117525fi.A03(this.A04, intent, fbUserSession2);
                            }
                            if (!C24750yX.areEqual(str, "FCM") && !C24750yX.areEqual(str, "FBNS")) {
                                return;
                            } else {
                                zAreEqual = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326635821096120L);
                            }
                            if (!zAreEqual) {
                                return;
                            }
                            C117525fi c117525fi2 = (C117525fi) this.A00.A00.get();
                            FbUserSession fbUserSession22 = this.A05;
                            Intent intent2 = new Intent();
                            intent2.putExtra("push_content", c186398pv.A01);
                            if (!C24750yX.areEqual(str, "FBNS")) {
                            }
                            strName = enumC110885Ia.name();
                            intent2.putExtra("push_source", strName);
                            intent2.putExtra("extra_notification_sender", c5j5.A03);
                            intent2.putExtra("extra_notification_id", c5j5.A05);
                            intent2.putExtra("job_id", c5j5.A04);
                            intent2.putExtra("push_arrived_timestamp", ((C0Js) this.A01.A00.get()).now());
                            pushInfraMetaData = c5j5.A02;
                            intent2.putExtra("push_infra_meta_data", pushInfraMetaData);
                            if (C24750yX.areEqual(str, "FBNS")) {
                            }
                            serializableValueOf = null;
                            l2 = null;
                            serializableValueOf = null;
                            if (enumC110885Ia2 != null) {
                            }
                            intent2.putExtra("notif_instance_key", serializableValueOf);
                            intent2.putExtra("notif_priority", c5j5.A00);
                            intent2.putExtra("original_notif_priority", c5j5.A01);
                            c117525fi2.A03(this.A04, intent2, fbUserSession22);
                        }
                    }
                };
        }
        return AbstractC272018e.A08((Context) this.A01, null, i);
    }
}
