package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat$CallStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.location.platform.api.Location;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.5VC */
/* loaded from: classes4.dex */
public final class C5VC implements InterfaceC161117gb {
    public int A00;
    public RemoteViews A01;
    public RemoteViews A02;
    public RemoteViews A03;
    public final Notification.Builder A04;
    public final Context A05;
    public final C1518078k A06;
    public final List A08 = new ArrayList();
    public final Bundle A07 = new Bundle();

    public C5VC(C1518078k c1518078k) {
        int iA03;
        Bundle[] bundleArr;
        C125735vu c125735vuA00;
        this.A06 = c1518078k;
        Context context = c1518078k.A0C;
        this.A05 = context;
        Notification.Builder builder = new Notification.Builder(context, c1518078k.A0S);
        this.A04 = builder;
        Notification notification = c1518078k.A08;
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(c1518078k.A0N).setContentText(c1518078k.A0M).setContentInfo(c1518078k.A0L).setContentIntent(c1518078k.A0A).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(c1518078k.A0B, (notification.flags & 128) != 0).setNumber(c1518078k.A02).setProgress(c1518078k.A05, c1518078k.A04, c1518078k.A0f);
        Notification.Builder builder2 = this.A04;
        IconCompat iconCompat = c1518078k.A0K;
        builder2.setLargeIcon(iconCompat == null ? null : AbstractC122055ou.A00(context, iconCompat));
        this.A04.setSubText(c1518078k.A0P).setUsesChronometer(c1518078k.A0i).setPriority(c1518078k.A03);
        ENQ enq = c1518078k.A0I;
        if (enq instanceof NotificationCompat$CallStyle) {
            NotificationCompat$CallStyle notificationCompat$CallStyle = (NotificationCompat$CallStyle) enq;
            PendingIntent pendingIntent = notificationCompat$CallStyle.A02;
            C125735vu c125735vuA002 = pendingIntent == null ? NotificationCompat$CallStyle.A00(notificationCompat$CallStyle.A03, notificationCompat$CallStyle, notificationCompat$CallStyle.A06, R.drawable.ic_call_decline, 2132019634, C01872._name_removed__res_0x7f180085) : NotificationCompat$CallStyle.A00(pendingIntent, notificationCompat$CallStyle, notificationCompat$CallStyle.A06, R.drawable.ic_call_decline, 2132019633, C01872._name_removed__res_0x7f180085);
            PendingIntent pendingIntent2 = notificationCompat$CallStyle.A01;
            if (pendingIntent2 == null) {
                c125735vuA00 = null;
            } else {
                boolean z = notificationCompat$CallStyle.A07;
                int i = R.drawable.ic_call_answer;
                int i2 = 2132019631;
                if (z) {
                    i = R.drawable.ic_call_answer_video;
                    i2 = 2132019632;
                }
                c125735vuA00 = NotificationCompat$CallStyle.A00(pendingIntent2, notificationCompat$CallStyle, notificationCompat$CallStyle.A05, i, i2, C01872._name_removed__res_0x7f180084);
            }
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(c125735vuA002);
            char c = 2;
            Iterator it = ((ENQ) notificationCompat$CallStyle).A00.A0W.iterator();
            while (it.hasNext()) {
                C125735vu c125735vu = (C125735vu) it.next();
                if (c125735vu.A09) {
                    arrayList.add(c125735vu);
                } else if (!c125735vu.A08.getBoolean("key_action_priority") && c > 1) {
                    arrayList.add(c125735vu);
                    c = 1;
                }
                if (c125735vuA00 != null && c == 1) {
                    arrayList.add(c125735vuA00);
                    c = 0;
                }
            }
            if (c125735vuA00 != null && c >= 1) {
                arrayList.add(c125735vuA00);
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                A00((C125735vu) it2.next());
            }
        } else {
            Iterator it3 = c1518078k.A0W.iterator();
            while (it3.hasNext()) {
                A00((C125735vu) it3.next());
            }
        }
        Bundle bundle = c1518078k.A0D;
        if (bundle != null) {
            this.A07.putAll(bundle);
        }
        this.A02 = c1518078k.A0F;
        this.A01 = c1518078k.A0E;
        this.A04.setShowWhen(c1518078k.A0g);
        int i3 = Build.VERSION.SDK_INT;
        this.A04.setLocalOnly(c1518078k.A0e);
        this.A04.setGroup(c1518078k.A0T);
        this.A04.setSortKey(c1518078k.A0V);
        this.A04.setGroupSummary(c1518078k.A0d);
        this.A00 = 0;
        this.A04.setCategory(c1518078k.A0R);
        this.A04.setColor(c1518078k.A01);
        this.A04.setVisibility(c1518078k.A06);
        this.A04.setPublicVersion(c1518078k.A09);
        this.A04.setSound(notification.sound, notification.audioAttributes);
        ArrayList arrayList2 = c1518078k.A0Y;
        if (!arrayList2.isEmpty()) {
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                this.A04.addPerson(AnonymousClass001.A0h(it4));
            }
        }
        this.A03 = c1518078k.A0G;
        ArrayList arrayList3 = c1518078k.A0X;
        if (arrayList3.size() > 0) {
            Bundle bundleA0G = c1518078k.A0D;
            if (bundleA0G == null) {
                bundleA0G = C18N.A0G();
                c1518078k.A0D = bundleA0G;
            }
            Bundle bundle2 = bundleA0G.getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? C18N.A0G() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundleA0G2 = C18N.A0G();
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                String string = Integer.toString(i4);
                C125735vu c125735vu2 = (C125735vu) arrayList3.get(i4);
                Bundle bundleA0G3 = C18N.A0G();
                IconCompat iconCompatA00 = c125735vu2.A02;
                if (iconCompatA00 != null) {
                    iA03 = iconCompatA00.A03();
                } else {
                    int i5 = c125735vu2.A00;
                    if (i5 != 0) {
                        iconCompatA00 = IconCompat.A00(null, "", i5);
                        c125735vu2.A02 = iconCompatA00;
                        iA03 = iconCompatA00.A03();
                    } else {
                        iA03 = 0;
                    }
                }
                bundleA0G3.putInt("icon", iA03);
                bundleA0G3.putCharSequence("title", c125735vu2.A00());
                bundleA0G3.putParcelable("actionIntent", c125735vu2.A01);
                Bundle bundle4 = new Bundle(c125735vu2.A08);
                bundle4.putBoolean("android.support.allowGeneratedReplies", c125735vu2.A04);
                bundleA0G3.putBundle(Location.EXTRAS, bundle4);
                C125745vv[] c125745vvArr = c125735vu2.A0A;
                if (c125745vvArr == null) {
                    bundleArr = null;
                } else {
                    int length = c125745vvArr.length;
                    bundleArr = new Bundle[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        C125745vv c125745vv = c125745vvArr[i6];
                        Bundle bundleA0G4 = C18N.A0G();
                        bundleA0G4.putString("resultKey", c125745vv.A03);
                        bundleA0G4.putCharSequence("label", c125745vv.A02);
                        bundleA0G4.putCharSequenceArray("choices", c125745vv.A06);
                        bundleA0G4.putBoolean("allowFreeFormInput", c125745vv.A05);
                        bundleA0G4.putBundle(Location.EXTRAS, c125745vv.A01);
                        Set set = c125745vv.A04;
                        if (!set.isEmpty()) {
                            ArrayList<String> arrayListA0u = AnonymousClass001.A0u(set.size());
                            Iterator it5 = set.iterator();
                            while (it5.hasNext()) {
                                AbstractC93734aB.A1a(arrayListA0u, it5);
                            }
                            bundleA0G4.putStringArrayList("allowedDataTypes", arrayListA0u);
                        }
                        bundleArr[i6] = bundleA0G4;
                    }
                }
                bundleA0G3.putParcelableArray("remoteInputs", bundleArr);
                bundleA0G3.putBoolean("showsUserInterface", c125735vu2.A06);
                bundleA0G3.putInt("semanticAction", c125735vu2.A07);
                bundleA0G2.putBundle(string, bundleA0G3);
            }
            bundle2.putBundle("invisible_actions", bundleA0G2);
            bundle3.putBundle("invisible_actions", bundleA0G2);
            Bundle bundleA0G5 = c1518078k.A0D;
            if (bundleA0G5 == null) {
                bundleA0G5 = C18N.A0G();
                c1518078k.A0D = bundleA0G5;
            }
            bundleA0G5.putBundle("android.car.EXTENSIONS", bundle2);
            this.A07.putBundle("android.car.EXTENSIONS", bundle3);
        }
        Object obj = c1518078k.A0Q;
        if (obj != null) {
            this.A04.setSmallIcon((Icon) obj);
        }
        this.A04.setExtras(c1518078k.A0D);
        this.A04.setRemoteInputHistory(null);
        RemoteViews remoteViews = c1518078k.A0F;
        if (remoteViews != null) {
            this.A04.setCustomContentView(remoteViews);
        }
        RemoteViews remoteViews2 = c1518078k.A0E;
        if (remoteViews2 != null) {
            this.A04.setCustomBigContentView(remoteViews2);
        }
        RemoteViews remoteViews3 = c1518078k.A0G;
        if (remoteViews3 != null) {
            this.A04.setCustomHeadsUpContentView(remoteViews3);
        }
        this.A04.setBadgeIconType(c1518078k.A00);
        this.A04.setSettingsText(c1518078k.A0O);
        this.A04.setShortcutId(c1518078k.A0U);
        this.A04.setTimeoutAfter(c1518078k.A07);
        this.A04.setGroupAlertBehavior(0);
        if (c1518078k.A0c) {
            this.A04.setColorized(c1518078k.A0b);
        }
        if (!TextUtils.isEmpty(c1518078k.A0S)) {
            this.A04.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        Iterator it6 = c1518078k.A0Z.iterator();
        while (it6.hasNext()) {
            this.A04.addPerson(AbstractC125775vy.A00((C125715vs) it6.next()));
        }
        if (i3 >= 29) {
            C5VE.A03(this.A04, c1518078k.A0a);
            C5VE.A01(C5VF.A00(c1518078k.A0H), this.A04);
            C127135yu c127135yu = c1518078k.A0J;
            if (c127135yu != null) {
                C5VE.A02(this.A04, c127135yu.A01());
            }
        }
        if (c1518078k.A0h) {
            if (this.A06.A0d) {
                this.A00 = 2;
            } else {
                this.A00 = 1;
            }
            this.A04.setVibrate(null);
            this.A04.setSound(null);
            int i7 = notification.defaults & (-2);
            notification.defaults = i7;
            int i8 = i7 & (-3);
            notification.defaults = i8;
            this.A04.setDefaults(i8);
            if (TextUtils.isEmpty(this.A06.A0T)) {
                this.A04.setGroup("silent");
            }
            this.A04.setGroupAlertBehavior(this.A00);
        }
    }

    private void A00(C125735vu c125735vu) {
        int i;
        IconCompat iconCompatA00 = c125735vu.A02;
        if (iconCompatA00 == null && (i = c125735vu.A00) != 0) {
            iconCompatA00 = IconCompat.A00(null, "", i);
            c125735vu.A02 = iconCompatA00;
        }
        Notification.Action.Builder builder = new Notification.Action.Builder(iconCompatA00 != null ? AbstractC122055ou.A00(null, iconCompatA00) : null, c125735vu.A00(), c125735vu.A01);
        C125745vv[] c125745vvArr = c125735vu.A0A;
        if (c125745vvArr != null) {
            int length = c125745vvArr.length;
            RemoteInput[] remoteInputArr = new RemoteInput[length];
            for (int i2 = 0; i2 < length; i2++) {
                remoteInputArr[i2] = AbstractC1285163q.A00(c125745vvArr[i2]);
            }
            for (int i3 = 0; i3 < length; i3++) {
                builder.addRemoteInput(remoteInputArr[i3]);
            }
        }
        Bundle bundle = new Bundle(c125735vu.A08);
        boolean z = c125735vu.A04;
        bundle.putBoolean("android.support.allowGeneratedReplies", z);
        builder.setAllowGeneratedReplies(z);
        int i4 = c125735vu.A07;
        bundle.putInt("android.support.action.semanticAction", i4);
        builder.setSemanticAction(i4);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            C5VE.A00(builder, c125735vu.A09);
            if (i5 >= 31) {
                AbstractC125765vx.A00(builder, c125735vu.A05);
            }
        }
        bundle.putBoolean("android.support.action.showsUserInterface", c125735vu.A06);
        builder.addExtras(bundle);
        this.A04.addAction(builder.build());
    }
}
