package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat$CallStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rtc.notification.NotificationDeletedBroadcastReceiver;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.988 */
/* loaded from: classes5.dex */
public abstract class AnonymousClass988 {
    public boolean A00;

    public static final PendingIntent A02(Context context, Intent intent, AnonymousClass988 anonymousClass988, int i, int i2, boolean z, boolean z2) {
        C072409y c072409y = new C072409y();
        c072409y.A0D(intent, context.getClassLoader());
        c072409y.A0A();
        if (z2) {
            c072409y.A00 = AbstractC061404v.A00();
            c072409y.A0B();
        }
        c072409y.A08 = anonymousClass988.A06().Ami();
        return z ? c072409y.A01(context, i, i2) : c072409y.A02(context, i, i2);
    }

    public static final C1518078k A03(PendingIntent pendingIntent, Context context, CallModel callModel, AnonymousClass988 anonymousClass988, String str, String str2, String str3, String str4, String str5, boolean z, boolean z2) {
        String strB2V = str5;
        String strB2W = str4;
        String strAsp = str2;
        Intent intent = new Intent(context, (Class<?>) NotificationDeletedBroadcastReceiver.class);
        intent.putExtra("notification_type_tag", str3);
        intent.putExtra("local_call_id", str);
        intent.putExtra("for_foreground", z2);
        InterfaceC22261Aih interfaceC22261AihA06 = anonymousClass988.A06();
        intent.putExtra("end_call_on_notification_dismiss", interfaceC22261AihA06.AmB());
        PendingIntent pendingIntentA02 = A02(context, intent, anonymousClass988, 7, 134217728, false, false);
        if (interfaceC22261AihA06.AnK().A0C && anonymousClass988.A00 && (strAsp = interfaceC22261AihA06.Asp()) == null) {
            strAsp = "incoming_calls_1";
        }
        C1518078k c1518078k = new C1518078k(context, strAsp);
        c1518078k.A03 = 2;
        c1518078k.A0M(false);
        if (str4 == null) {
            strB2W = interfaceC22261AihA06.B2W(callModel);
        }
        c1518078k.A0K(strB2W);
        if (str5 == null) {
            strB2V = interfaceC22261AihA06.B2V(callModel);
        }
        c1518078k.A0J(strB2V);
        C1518078k.A03(c1518078k, 2, true);
        c1518078k.A0A(pendingIntent);
        c1518078k.A0B(pendingIntentA02);
        c1518078k.A09(0L);
        InterfaceC22261Aih interfaceC22261AihA062 = anonymousClass988.A06();
        c1518078k.A08(z ? interfaceC22261AihA062.BN8() : interfaceC22261AihA062.AZx());
        if (interfaceC22261AihA06.AnK().A0D) {
            c1518078k.A0R = "call";
        }
        return c1518078k;
    }

    private InterfaceC22261Aih A06() {
        return this instanceof C8o3 ? ((C8o3) this).A01 : ((C9UZ) this).A00;
    }

    private final boolean A08() {
        return Build.VERSION.SDK_INT >= 31 && AbstractC165627oS.A1a(A06().AnK().A01);
    }

    public Notification A04(Context context, BT1 bt1, AbstractC186988qx abstractC186988qx, String str, String str2) {
        if (!(this instanceof C8o3)) {
            return null;
        }
        C8o3 c8o3 = (C8o3) this;
        C18O.A1L(str2, 2, abstractC186988qx);
        InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s);
        CallModel callModel = (CallModel) abstractC186988qx.A06(interfaceC881448s);
        if (callModel.inCallState != 2) {
            return null;
        }
        boolean z = callModel.inviteRequestedVideo;
        InterfaceC22261Aih interfaceC22261Aih = c8o3.A01;
        String strAsp = interfaceC22261Aih.Asp();
        if (strAsp == null) {
            strAsp = "incoming_calls_1";
        }
        String str3 = bt1.A01;
        String str4 = bt1.A00;
        C1518078k c1518078kA03 = A03(A02(context, c8o3.A06().ALD(context, str2), c8o3, 5, 134217728, true, false), context, callModel, c8o3, str2, strAsp, "multi_call", str3, str4, z, false);
        if (interfaceC22261Aih.AnK().A0B) {
            c1518078kA03.A0F(c8o3.A00, 2);
            c1518078kA03.A08.vibrate = c8o3.A03;
        }
        C185548ny c185548nyB1D = interfaceC22261Aih.B1D();
        if (c185548nyB1D == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C0M4 c0m4 = c185548nyB1D.A01.A07.A00;
        C8MG c8mg = (C8MG) c0m4.get();
        C8MK c8mk = C8MK.A03;
        C8ML c8ml = new C8ML(context, c8mg, c8mk, str);
        c8ml.A02 = new C9HS(str2, str, z, false);
        PendingIntent pendingIntentA02 = A02(context, c8ml.A00(), c8o3, 10, 134217728, true, false);
        c1518078kA03.A0A(pendingIntentA02);
        c1518078kA03.A0B = pendingIntentA02;
        C1518078k.A03(c1518078kA03, 128, true);
        c1518078kA03.A03 = 2;
        Intent intentA08 = AnonymousClass001.A08(AbstractC76793hO.A00(422));
        intentA08.putExtra("local_call_id", str2);
        PendingIntent pendingIntentA022 = A02(context, intentA08, c8o3, 8, 268435456, false, false);
        C8ML c8ml2 = new C8ML(context, (C8MG) c0m4.get(), c8mk, str);
        c8ml2.A02 = new C9HS(str2, str, z, true);
        PendingIntent pendingIntentA023 = A02(context, c8ml2.A00(), c8o3, 9, 268435456, true, false);
        if (c8o3.A08()) {
            if (pendingIntentA022 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (pendingIntentA023 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Bitmap bitmapAbR = interfaceC22261Aih.AbR();
            NotificationCompat$CallStyle notificationCompat$CallStyleA01 = NotificationCompat$CallStyle.A01(pendingIntentA022, pendingIntentA023, new C125715vs(bitmapAbR != null ? IconCompat.A01(bitmapAbR) : null, str3, null, null, false, false));
            c1518078kA03.A01 = interfaceC22261Aih.AWs(context);
            c1518078kA03.A0I(notificationCompat$CallStyleA01);
        } else if (!C8o3.A01(pendingIntentA022, pendingIntentA023, null, context, c1518078kA03, interfaceC22261Aih, str3, str4, z)) {
            c1518078kA03.A01 = interfaceC22261Aih.AWs(context);
            c1518078kA03.A0C(pendingIntentA022, C8o3.A00(context, C01872._name_removed__res_0x7f18037c, 2132031946), interfaceC22261Aih.AmA());
            c1518078kA03.A0C(pendingIntentA023, C8o3.A00(context, C01872._name_removed__res_0x7f18037b, 2132031914), interfaceC22261Aih.AZx());
        }
        return c1518078kA03.A06();
    }

    /* JADX WARN: Removed duplicated region for block: B:215:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x040d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Notification A05(Context context, AbstractC186988qx abstractC186988qx, String str, boolean z, boolean z2) {
        String str2;
        ArrayList arrayList;
        Object next;
        String strB3J;
        boolean z3;
        boolean z4;
        PendingIntent pendingIntentA02;
        PendingIntent pendingIntent;
        int iAZx;
        int i;
        int i2;
        if (!(this instanceof C8o3)) {
            C9UZ c9uz = (C9UZ) this;
            InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            CallModel callModel = (CallModel) abstractC186988qx.A06(interfaceC881448s);
            if (callModel == null || (arrayList = callModel.remoteParticipants) == null) {
                str2 = null;
            } else {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    String str3 = ((CallParticipant) next).userId;
                    if (str3 != null && !str3.equals(ConstantsKt.CAMERA_ID_FRONT)) {
                        break;
                    }
                }
                CallParticipant callParticipant = (CallParticipant) next;
                if (callParticipant != null) {
                    str2 = callParticipant.userId;
                }
            }
            C24750yX.A0F(callModel);
            AGO ago = c9uz.A00;
            Intent intent = ago.A03;
            if (str2 != null) {
                intent.putExtra(AbstractC76793hO.A00(654), str2);
            }
            C1518078k c1518078kA03 = A03(A02(context, intent, c9uz, 5, 134217728, true, false), context, callModel, c9uz, str, "meta_ai_voice_sessions_1", AbstractC93724aA.A00(93), null, null, z, z2);
            PendingIntent pendingIntentA022 = A02(context, ago.AKG(context, str), c9uz, 3, 134217728, false, true);
            ago.A5c(context, c1518078kA03, abstractC186988qx, str);
            if (!c9uz.A08() || !z2) {
                c1518078kA03.A0C(pendingIntentA022, context.getString(2132026809), ago.A00);
            } else {
                if (pendingIntentA022 == null) {
                    throw AnonymousClass001.A0O();
                }
                c1518078kA03.A0I(NotificationCompat$CallStyle.A02(pendingIntentA022, new C125715vs(IconCompat.A01(ago.AbR()), ago.B2W(callModel), null, null, false, false)));
            }
            if (C8R2.A0B(callModel)) {
                c1518078kA03.A09((callModel.callConnectedTimestampMs - SystemClock.uptimeMillis()) + System.currentTimeMillis());
                c1518078kA03.A0i = true;
            }
            try {
                return c1518078kA03.A06();
            } catch (NullPointerException e) {
                C78333kU.A00.A05("MetaAiRtcNotificationCreator", "buildNotification for Meta AI Voice", e);
                return null;
            }
        }
        C8o3 c8o3 = (C8o3) this;
        InterfaceC881448s interfaceC881448s2 = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s2);
        CallModel callModel2 = (CallModel) abstractC186988qx.A06(interfaceC881448s2);
        int i3 = callModel2.inCallState;
        C78333kU c78333kU = C78333kU.A00;
        c78333kU.A04("DefaultRtcNotificationCreator", AbstractC10760Rg.A0V("buildNotification for InCallState: ", i3), null);
        if (i3 == 0) {
            InterfaceC22261Aih interfaceC22261AihA06 = c8o3.A06();
            String strB3J2 = interfaceC22261AihA06.B3J();
            if (strB3J2 == null) {
                strB3J2 = "ongoing_calls";
            }
            Notification notificationA06 = A03(A02(context, interfaceC22261AihA06.ALD(context, str), c8o3, 5, 134217728, true, false), context, callModel2, c8o3, str, strB3J2, "idle", null, null, false, false).A06();
            C24750yX.A0C(notificationA06);
            return notificationA06;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                InterfaceC22261Aih interfaceC22261Aih = c8o3.A01;
                boolean z5 = z;
                InterfaceC22261Aih interfaceC22261AihA062 = c8o3.A06();
                if (interfaceC22261AihA062.D9E()) {
                    strB3J = interfaceC22261AihA062.Asp();
                    if (strB3J == null) {
                        strB3J = "incoming_calls_1";
                    }
                } else {
                    strB3J = c8o3.A06().B3J();
                    if (strB3J == null) {
                        strB3J = "ongoing_calls";
                    }
                }
                PendingIntent pendingIntentA023 = null;
                C1518078k c1518078kA032 = A03(A02(context, c8o3.A06().ALD(context, str), c8o3, 5, 134217728, true, false), context, callModel2, c8o3, str, strB3J, "incoming", null, null, z5, z2);
                if (interfaceC22261Aih.AnK().A0B) {
                    c1518078kA032.A0F(c8o3.A00, 2);
                    c1518078kA032.A08.vibrate = c8o3.A03;
                }
                boolean z6 = c8o3.A08() && (z2 || AbstractC165627oS.A1a(interfaceC22261Aih.AnK().A05) || AbstractC165627oS.A1a(interfaceC22261Aih.AnK().A00));
                if (!z2) {
                    z3 = z6;
                }
                if (interfaceC22261Aih.D9E() || z3) {
                    c1518078kA032.A0B = A02(context, interfaceC22261Aih.AKb(context, str), c8o3, 4, 134217728, true, false);
                    C1518078k.A03(c1518078kA032, 128, true);
                }
                PendingIntent pendingIntentA024 = A02(context, interfaceC22261Aih.AK0(str), c8o3, 1, 268435456, false, true);
                if (!z5) {
                    z4 = false;
                    pendingIntentA02 = A02(context, interfaceC22261Aih.AJS(context, str, false, false), c8o3, 6, 268435456, true, false);
                    pendingIntent = pendingIntentA02;
                    if (pendingIntentA02 == null) {
                    }
                    if (pendingIntentA023 != null || pendingIntentA02 == null) {
                        pendingIntentA023 = null;
                    }
                    if (z6) {
                        if (!C8o3.A01(pendingIntentA024, pendingIntent, pendingIntentA023, context, c1518078kA032, interfaceC22261Aih, interfaceC22261Aih.B2W(callModel2), interfaceC22261Aih.B2V(callModel2), z4)) {
                            if (z4) {
                                boolean z7 = interfaceC22261Aih.AnK().A0F;
                                c1518078kA032.A01 = interfaceC22261Aih.AWs(context);
                                c1518078kA032.A0C(pendingIntentA024, C8o3.A00(context, C01872._name_removed__res_0x7f18037c, 2132031946), interfaceC22261Aih.AmA());
                                if (z7 && pendingIntentA023 == null) {
                                    iAZx = interfaceC22261Aih.BN8();
                                } else {
                                    iAZx = interfaceC22261Aih.AZx();
                                    i = R.color._name_removed__res_0x7f060008;
                                    i2 = 2132031918;
                                    if (pendingIntentA023 == null) {
                                    }
                                    c1518078kA032.A0C(pendingIntent, C8o3.A00(context, i, i2), iAZx);
                                    if (pendingIntentA023 != null) {
                                        c1518078kA032.A0C(pendingIntentA023, C8o3.A00(context, C01872._name_removed__res_0x7f18037b, 2132031919), z7 ? interfaceC22261Aih.BN8() : interfaceC22261Aih.AZx());
                                    }
                                }
                                i = C01872._name_removed__res_0x7f18037b;
                                i2 = 2132031914;
                                if (z7) {
                                    i2 = 2132031919;
                                }
                                c1518078kA032.A0C(pendingIntent, C8o3.A00(context, i, i2), iAZx);
                                if (pendingIntentA023 != null) {
                                }
                            }
                        }
                    } else {
                        if (pendingIntentA024 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (pendingIntent == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strB2W = interfaceC22261Aih.B2W(callModel2);
                        Bitmap bitmapAbR = interfaceC22261Aih.AbR();
                        C125715vs c125715vs = new C125715vs(bitmapAbR != null ? IconCompat.A01(bitmapAbR) : null, strB2W, null, null, false, false);
                        PendingIntent pendingIntent2 = pendingIntentA023;
                        if (pendingIntentA023 == null) {
                            pendingIntent2 = pendingIntent;
                        }
                        NotificationCompat$CallStyle notificationCompat$CallStyleA01 = NotificationCompat$CallStyle.A01(pendingIntentA024, pendingIntent2, c125715vs);
                        if (interfaceC22261Aih.AnK().A0F) {
                            notificationCompat$CallStyleA01.A07 = z4;
                        }
                        c1518078kA032.A01 = interfaceC22261Aih.AWs(context);
                        c1518078kA032.A0I(notificationCompat$CallStyleA01);
                        if (pendingIntentA023 != null) {
                            c1518078kA032.A0C(pendingIntent, context.getString(2132031917), 0);
                        }
                    }
                    Notification notificationA062 = c1518078kA032.A06();
                    C24750yX.A0C(notificationA062);
                    notificationA062.flags |= 4;
                    return notificationA062;
                }
                z4 = true;
                pendingIntentA023 = A02(context, interfaceC22261Aih.AJS(context, str, true, true), c8o3, 2, 268435456, true, false);
                interfaceC22261Aih.AnK();
                pendingIntentA02 = null;
                pendingIntent = pendingIntentA023;
                if (pendingIntentA023 != null) {
                    pendingIntentA023 = null;
                }
                if (z6) {
                }
                Notification notificationA0622 = c1518078kA032.A06();
                C24750yX.A0C(notificationA0622);
                notificationA0622.flags |= 4;
                return notificationA0622;
            }
            if (i3 != 4 && i3 != 5 && i3 != 6 && i3 != 7) {
                return null;
            }
        }
        InterfaceC881448s interfaceC881448s3 = CallModel.CONVERTER;
        C24750yX.A0D(interfaceC881448s3);
        CallModel callModel3 = (CallModel) abstractC186988qx.A06(interfaceC881448s3);
        InterfaceC22261Aih interfaceC22261Aih2 = c8o3.A01;
        PendingIntent pendingIntentA025 = A02(context, interfaceC22261Aih2.ALD(context, str), c8o3, 5, 134217728, true, false);
        String strB3J3 = c8o3.A06().B3J();
        if (strB3J3 == null) {
            strB3J3 = "ongoing_calls";
        }
        C1518078k c1518078kA033 = A03(pendingIntentA025, context, callModel3, c8o3, str, strB3J3, "ongoing", null, null, z, z2);
        c1518078kA033.A01 = interfaceC22261Aih2.AWs(context);
        c1518078kA033.A0b = true;
        c1518078kA033.A0c = true;
        PendingIntent pendingIntentA026 = A02(context, interfaceC22261Aih2.AKG(context, str), c8o3, 3, 134217728, interfaceC22261Aih2.BE4(), true);
        boolean zA1a = AbstractC165627oS.A1a(interfaceC22261Aih2.AnK().A00);
        if (!c8o3.A08() || (!z2 && !zA1a)) {
            c1518078kA033.A0C(pendingIntentA026, context.getString(2132031951), interfaceC22261Aih2.AmA());
        } else {
            if (pendingIntentA026 == null) {
                throw AnonymousClass001.A0O();
            }
            String strB2W2 = interfaceC22261Aih2.B2W(callModel3);
            Bitmap bitmapAbR2 = interfaceC22261Aih2.AbR();
            NotificationCompat$CallStyle notificationCompat$CallStyleA02 = NotificationCompat$CallStyle.A02(pendingIntentA026, new C125715vs(bitmapAbR2 != null ? IconCompat.A01(bitmapAbR2) : null, strB2W2, null, null, false, false));
            c1518078kA033.A01 = interfaceC22261Aih2.AWs(context);
            c1518078kA033.A0I(notificationCompat$CallStyleA02);
            if (zA1a) {
                c1518078kA033.A0B = pendingIntentA025;
                C1518078k.A03(c1518078kA033, 128, false);
            }
        }
        if (C8R2.A0B(callModel3)) {
            c1518078kA033.A09((callModel3.callConnectedTimestampMs - SystemClock.uptimeMillis()) + System.currentTimeMillis());
            c1518078kA033.A0i = true;
        }
        interfaceC22261Aih2.A5c(context, c1518078kA033, abstractC186988qx, str);
        try {
            return c1518078kA033.A06();
        } catch (NullPointerException e2) {
            c78333kU.A05("DefaultRtcNotificationCreator", "buildOngoingNotification", e2);
            return null;
        }
    }

    public String A07() {
        return this instanceof C8o3 ? ((C8o3) this).A02 : "meta_ai_voice_sessions_1";
    }
}
