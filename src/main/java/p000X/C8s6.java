package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.tincan.msys.TincanMsysMediaTranscodingHelper;
import com.facebook.msys.mci.NotificationCenterInternal;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.List;
import java.util.Map;

/* renamed from: X.8s6 */
/* loaded from: classes5.dex */
public final class C8s6 implements NotificationCenterInternal.NotificationCallbackInternal, C4BH {

    /* renamed from: $t */
    public final int f510$t;
    public final Object A00;

    public C8s6(C179908d1 c179908d1, int i) {
        this.f510$t = i;
        this.A00 = c179908d1;
    }

    public static MediaResource A00(Object obj, C0K4 c0k4) {
        return (MediaResource) ((C95A) ((C0M4) c0k4.getValue()).get()).A01.get(obj);
    }

    @Override // com.facebook.msys.mci.NotificationCenterInternal.NotificationCallbackInternal
    public void onNewNotification(String str, InterfaceC89124Do interfaceC89124Do, Map map) {
        GLD gldA00;
        C117495fe c117495fe;
        C30333EIp c30333EIp;
        String str2;
        Object[] objArr;
        String str3;
        String str4;
        switch (this.f510$t) {
            case 0:
                if (map != null) {
                    C179908d1 c179908d1 = (C179908d1) this.A00;
                    Object obj = map.get("MCAMediaSendOfflineThreadingIdUserInfoKey");
                    Object obj2 = null;
                    if (obj instanceof String) {
                        obj2 = obj;
                    }
                    Object obj3 = map.get("MCAMediaSendSubJobIdArrayUserInfokey");
                    List list = (List) (obj3 instanceof List ? obj3 : null);
                    if (list != null && list.size() == 1 && obj2 != null) {
                        MediaResource mediaResourceA00 = A00(obj2, c179908d1.A0E);
                        if (mediaResourceA00 != null) {
                            gldA00 = GLD.A00(mediaResourceA00);
                            c117495fe = (C117495fe) ((C0M4) c179908d1.A0D.getValue()).get();
                            c30333EIp = C30333EIp.A0C;
                            c117495fe.A02(gldA00, c30333EIp);
                            break;
                        } else {
                            str2 = C179908d1.A0F;
                            objArr = new Object[]{obj2};
                            str3 = "[phase1] mediaResource for this threading id, %s, does not exist";
                            C18960nH.A0N(str2, str3, objArr);
                            break;
                        }
                    }
                }
                break;
            case 1:
                if (map != null) {
                    C179908d1 c179908d12 = (C179908d1) this.A00;
                    Object obj4 = map.get("MCAMediaSendOfflineThreadingIdUserInfoKey");
                    if ((obj4 instanceof String) && obj4 != null) {
                        MediaResource mediaResourceA002 = A00(obj4, c179908d12.A0E);
                        if (mediaResourceA002 != null) {
                            ((C117495fe) ((C0M4) c179908d12.A0D.getValue()).get()).A01(GLD.A00(mediaResourceA002));
                            break;
                        } else {
                            str2 = C179908d1.A0F;
                            objArr = new Object[]{obj4};
                            str3 = "[cancel] mediaResource for this threading id, %s, does not exist";
                            C18960nH.A0N(str2, str3, objArr);
                            break;
                        }
                    }
                }
                break;
            case 2:
                if (map != null) {
                    C179908d1 c179908d13 = (C179908d1) this.A00;
                    Object obj5 = map.get("MCAMediaSendOfflineThreadingIdUserInfoKey");
                    Object obj6 = obj5 instanceof String ? obj5 : null;
                    Object obj7 = map.get("MCAMediaSendFailureReasonUserInfoKey");
                    if ((obj7 instanceof Integer) && obj7 != null) {
                        C18960nH.A0N(C179908d1.A0F, "Media uploading failed due to %d", obj7);
                    }
                    if (obj6 != null) {
                        MediaResource mediaResourceA003 = A00(obj6, c179908d13.A0E);
                        if (mediaResourceA003 != null) {
                            gldA00 = GLD.A00(mediaResourceA003);
                            c117495fe = (C117495fe) ((C0M4) c179908d13.A0D.getValue()).get();
                            c30333EIp = C30333EIp.A09;
                            c117495fe.A02(gldA00, c30333EIp);
                            break;
                        } else {
                            str2 = C179908d1.A0F;
                            objArr = new Object[]{obj6};
                            str3 = "[failure] mediaResource for this threading id, %s, does not exist";
                            C18960nH.A0N(str2, str3, objArr);
                            break;
                        }
                    }
                }
                break;
            case 3:
                if (map != null) {
                    C179908d1 c179908d14 = (C179908d1) this.A00;
                    Object obj8 = map.get("MCAMediaSendProgressUserInfoKey");
                    if (!(obj8 instanceof Map)) {
                        obj8 = null;
                    }
                    Map map2 = (Map) obj8;
                    if (map2 != null && map2.size() == 1) {
                        Map.Entry entryA13 = AnonymousClass001.A13(AnonymousClass001.A12(map2));
                        Object key = entryA13.getKey();
                        double dDoubleValue = ((Number) entryA13.getValue()).doubleValue();
                        MediaResource mediaResourceA004 = A00(key, c179908d14.A0A);
                        if (mediaResourceA004 != null) {
                            C273418w.A0G(c179908d14.A03);
                            double dA00 = C117405fV.A00(mediaResourceA004.A0R, 1.0d, dDoubleValue, false);
                            GLD gldA002 = GLD.A00(mediaResourceA004);
                            InterfaceC50553OYf interfaceC50553OYf = c179908d14.A09;
                            Number number = (Number) interfaceC50553OYf.AsH(gldA002);
                            if (number == null || number.doubleValue() <= dA00) {
                                interfaceC50553OYf.Cju(gldA002, Double.valueOf(dA00));
                                C49Y c49y = (C49Y) c179908d14.A0B.getValue();
                                Intent intentA08 = AnonymousClass001.A08(AbstractC93724aA.A00(75));
                                intentA08.putExtra("resource", mediaResourceA004);
                                intentA08.putExtra(MDo.__redex_internal_original_name, dA00);
                                c49y.Cur(intentA08);
                                break;
                            }
                        } else {
                            str2 = C179908d1.A0F;
                            objArr = new Object[]{key};
                            str3 = "mediaResource for this attachment id, %s, does not exist";
                            C18960nH.A0N(str2, str3, objArr);
                            break;
                        }
                    }
                }
                break;
            default:
                if (map != null) {
                    C179908d1 c179908d15 = (C179908d1) this.A00;
                    Object obj9 = map.get("MCAMediaSendOfflineThreadingIdUserInfoKey");
                    if ((obj9 instanceof String) && (str4 = (String) obj9) != null) {
                        C0K4 c0k4 = c179908d15.A0E;
                        MediaResource mediaResourceA005 = A00(str4, c0k4);
                        if (mediaResourceA005 != null) {
                            ((C117495fe) ((C0M4) c179908d15.A0D.getValue()).get()).A02(GLD.A00(mediaResourceA005), C30333EIp.A0A);
                            C273418w.A0G(c179908d15.A02);
                            FbUserSession fbUserSession = c179908d15.A00;
                            String strA0c = AnonymousClass001.A0c(str4, ((C95A) ((C0M4) c0k4.getValue()).get()).A00);
                            C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "ls_media_upload_success");
                            if (c62112rgA0A.isSampled()) {
                                C9B2 c9b2 = new C9B2();
                                c9b2.A07(AbstractC93724aA.A00(30), ConstantsKt.CAMERA_ID_FRONT);
                                c9b2.A07("media_id", strA0c);
                                AbstractC165607oQ.A1I(c9b2, "background_task", 1);
                                C9B5 c9b5 = new C9B5();
                                c9b5.A07("offline_threading_id", str4);
                                C9B6 c9b6 = new C9B6();
                                String strA00 = ECE.A00(57);
                                c9b6.A02(c9b5, strA00);
                                C9B3 c9b3 = new C9B3();
                                c9b3.A07("message_id", null);
                                C9B4 c9b4 = new C9B4();
                                c9b4.A02(c9b3, strA00);
                                C9B9 c9b9 = new C9B9();
                                String strA002 = AbstractC93724aA.A00(1677);
                                c9b9.A06(strA002, 0L);
                                C9BA c9ba = new C9BA();
                                c9ba.A02(c9b9, strA00);
                                C9B7 c9b7 = new C9B7();
                                c9b7.A07(AbstractC93724aA.A00(7), null);
                                C9B8 c9b8 = new C9B8();
                                c9b8.A02(c9b7, strA00);
                                c62112rgA0A.A7h(c9b2, "media");
                                c62112rgA0A.A7h(c9b6, "offline_threading_id");
                                c62112rgA0A.A7h(c9b4, "message_id");
                                c62112rgA0A.A7h(c9ba, strA002);
                                c62112rgA0A.A7h(c9b8, "session_id");
                                c62112rgA0A.Beo();
                            }
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putParcelable("msys_encrypted_media_resource", new OpaqueParcelable(mediaResourceA005));
                            C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(TincanMsysMediaTranscodingHelper.class), (BlueServiceOperationFactory) C273418w.A0D(c179908d15.A01), "TincanMsysEncryptedDeleteAttachment", 69573187), true);
                            break;
                        } else {
                            str2 = C179908d1.A0F;
                            objArr = new Object[]{str4};
                            str3 = "[success] mediaResource for this threading id, %s, does not exist";
                            C18960nH.A0N(str2, str3, objArr);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
