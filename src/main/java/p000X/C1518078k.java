package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.LocusId;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.notify.type.MessageReactionNotification;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.rtc.callstatus.notification.MissedCallNotification;
import com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.generic.notify.MessengerGenericTincanMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.78k */
/* loaded from: classes4.dex */
public class C1518078k {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public Notification A08;
    public Notification A09;
    public PendingIntent A0A;
    public PendingIntent A0B;
    public Context A0C;
    public Bundle A0D;
    public RemoteViews A0E;
    public RemoteViews A0F;
    public RemoteViews A0G;
    public C5VF A0H;
    public ENQ A0I;
    public C127135yu A0J;
    public IconCompat A0K;
    public CharSequence A0L;
    public CharSequence A0M;
    public CharSequence A0N;
    public CharSequence A0O;
    public CharSequence A0P;
    public Object A0Q;
    public String A0R;
    public String A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public ArrayList A0W;
    public ArrayList A0X;

    @Deprecated
    public ArrayList A0Y;
    public ArrayList A0Z;
    public boolean A0a;
    public boolean A0b;
    public boolean A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;

    /* JADX WARN: Removed duplicated region for block: B:133:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1518078k(Notification notification, Context context) {
        int i;
        int length;
        Bundle bundle;
        Bundle[] bundleArr;
        Bundle[] bundleArr2;
        int length2;
        LocusId locusIdA01;
        this(context, notification.getChannelId());
        Bundle bundle2 = notification.extras;
        ENQ enqA03 = ENQ.A03(notification);
        Bundle bundle3 = notification.extras;
        String strA00 = AbstractC76793hO.A00(368);
        A0K(bundle3.getCharSequence(strA00));
        A0J(notification.extras.getCharSequence("android.text"));
        this.A0L = A02(notification.extras.getCharSequence("android.infoText"));
        this.A0P = A02(notification.extras.getCharSequence("android.subText"));
        this.A0O = A02(notification.getSettingsText());
        A0I(enqA03);
        this.A0T = notification.getGroup();
        this.A0d = AnonymousClass001.A1N(notification.flags & 512);
        int i2 = Build.VERSION.SDK_INT;
        C127135yu c127135yuA00 = null;
        if (i2 >= 29 && (locusIdA01 = AbstractC157957aw.A01(notification)) != null) {
            c127135yuA00 = C127135yu.A00(locusIdA01);
        }
        this.A0J = c127135yuA00;
        A09(notification.when);
        this.A0g = notification.extras.getBoolean("android.showWhen");
        this.A0i = notification.extras.getBoolean("android.showChronometer");
        A0M(AnonymousClass001.A1N(notification.flags & 16));
        A0N(AnonymousClass001.A1N(notification.flags & 8));
        A03(this, 2, AnonymousClass001.A1N(notification.flags & 2));
        this.A0e = AnonymousClass001.A1N(notification.flags & 256);
        A0D(notification.largeIcon);
        this.A00 = notification.getBadgeIconType();
        this.A0R = notification.category;
        this.A0H = i2 >= 29 ? C5VF.A01(AbstractC157957aw.A00(notification)) : null;
        this.A02 = notification.number;
        A0L(notification.tickerText);
        A0A(notification.contentIntent);
        A0B(notification.deleteIntent);
        PendingIntent pendingIntent = notification.fullScreenIntent;
        boolean zA1N = AnonymousClass001.A1N(notification.flags & 128);
        this.A0B = pendingIntent;
        A03(this, 128, zA1N);
        A0F(notification.sound, notification.audioStreamType);
        long[] jArr = notification.vibrate;
        Notification notification2 = this.A08;
        notification2.vibrate = jArr;
        int i3 = notification.ledARGB;
        int i4 = notification.ledOnMS;
        int i5 = notification.ledOffMS;
        notification2.ledARGB = i3;
        notification2.ledOnMS = i4;
        notification2.ledOffMS = i5;
        if (i4 != 0) {
            i = i5 == 0 ? 0 : 1;
        }
        notification2.flags = i | (notification2.flags & (-2));
        A07(notification.defaults);
        this.A03 = notification.priority;
        this.A01 = notification.color;
        this.A06 = notification.visibility;
        this.A09 = notification.publicVersion;
        this.A0V = notification.getSortKey();
        this.A07 = notification.getTimeoutAfter();
        this.A0U = notification.getShortcutId();
        int i6 = bundle2.getInt("android.progressMax");
        int i7 = bundle2.getInt("android.progress");
        boolean z = bundle2.getBoolean("android.progressIndeterminate");
        this.A05 = i6;
        this.A04 = i7;
        this.A0f = z;
        this.A0a = i2 >= 29 ? AbstractC157957aw.A02(notification) : false;
        int i8 = notification.icon;
        int i9 = notification.iconLevel;
        Notification notification3 = this.A08;
        notification3.icon = i8;
        notification3.iconLevel = i9;
        Bundle bundle4 = notification.extras;
        if (bundle4 != null) {
            Bundle bundle5 = new Bundle(bundle4);
            bundle5.remove(strA00);
            bundle5.remove("android.text");
            bundle5.remove("android.infoText");
            bundle5.remove("android.subText");
            bundle5.remove("android.intent.extra.CHANNEL_ID");
            bundle5.remove("android.intent.extra.CHANNEL_GROUP_ID");
            bundle5.remove("android.showWhen");
            bundle5.remove("android.progress");
            bundle5.remove("android.progressMax");
            bundle5.remove("android.progressIndeterminate");
            bundle5.remove("android.chronometerCountDown");
            bundle5.remove("android.colorized");
            bundle5.remove("android.people.list");
            bundle5.remove("android.people");
            bundle5.remove("android.support.sortKey");
            bundle5.remove("android.support.groupKey");
            bundle5.remove("android.support.isGroupSummary");
            bundle5.remove("android.support.localOnly");
            bundle5.remove("android.support.actionExtras");
            Bundle bundle6 = bundle5.getBundle("android.car.EXTENSIONS");
            if (bundle6 != null) {
                Bundle bundle7 = new Bundle(bundle6);
                bundle7.remove("invisible_actions");
                bundle5.putBundle("android.car.EXTENSIONS", bundle7);
            }
            if (enqA03 != null) {
                enqA03.A06(bundle5);
            }
            Bundle bundle8 = this.A0D;
            if (bundle8 == null) {
                this.A0D = new Bundle(bundle5);
            } else {
                bundle8.putAll(bundle5);
            }
        }
        this.A0Q = notification.getSmallIcon();
        Icon largeIcon = notification.getLargeIcon();
        if (largeIcon != null) {
            this.A0K = AbstractC122055ou.A01(largeIcon);
        }
        Notification.Action[] actionArr = notification.actions;
        int i10 = 0;
        if (actionArr != null && (length2 = actionArr.length) != 0) {
            int i11 = 0;
            do {
                A0G(C125725vt.A00(actionArr[i11]).A01());
                i11++;
            } while (i11 < length2);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Bundle bundle9 = notification.extras.getBundle("android.car.EXTENSIONS");
        if (bundle9 != null && (bundle = bundle9.getBundle("invisible_actions")) != null) {
            for (int i12 = 0; i12 < bundle.size(); i12++) {
                Bundle bundle10 = bundle.getBundle(Integer.toString(i12));
                Bundle bundle11 = bundle10.getBundle(Location.EXTRAS);
                boolean z2 = bundle11 != null ? bundle11.getBoolean("android.support.allowGeneratedReplies", false) : false;
                int i13 = bundle10.getInt("icon");
                CharSequence charSequence = bundle10.getCharSequence("title");
                PendingIntent pendingIntent2 = (PendingIntent) bundle10.getParcelable("actionIntent");
                Bundle bundle12 = bundle10.getBundle(Location.EXTRAS);
                Parcelable[] parcelableArray = bundle10.getParcelableArray("remoteInputs");
                if ((parcelableArray instanceof Bundle[]) || parcelableArray == null) {
                    bundleArr = (Bundle[]) parcelableArray;
                } else {
                    bundleArr = (Bundle[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Bundle[].class);
                    bundle10.putParcelableArray("remoteInputs", bundleArr);
                }
                C125745vv[] c125745vvArrA05 = A05(bundleArr);
                Parcelable[] parcelableArray2 = bundle10.getParcelableArray("dataOnlyRemoteInputs");
                if ((parcelableArray2 instanceof Bundle[]) || parcelableArray2 == null) {
                    bundleArr2 = (Bundle[]) parcelableArray2;
                } else {
                    bundleArr2 = (Bundle[]) Arrays.copyOf(parcelableArray2, parcelableArray2.length, Bundle[].class);
                    bundle10.putParcelableArray("dataOnlyRemoteInputs", bundleArr2);
                }
                C125745vv[] c125745vvArrA052 = A05(bundleArr2);
                int i14 = bundle10.getInt("semanticAction");
                boolean z3 = bundle10.getBoolean("showsUserInterface");
                IconCompat iconCompatA00 = null;
                if (i13 != 0) {
                    iconCompatA00 = IconCompat.A00(null, "", i13);
                }
                arrayListA0t.add(new C125735vu(pendingIntent2, bundle12, iconCompatA00, charSequence, c125745vvArrA05, c125745vvArrA052, i14, z2, z3, false, false));
            }
        }
        if (!arrayListA0t.isEmpty()) {
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    this.A0X.add(next);
                }
            }
        }
        String[] stringArray = notification.extras.getStringArray("android.people");
        if (stringArray != null && (length = stringArray.length) != 0) {
            do {
                String str = stringArray[i10];
                if (str != null && !str.isEmpty()) {
                    this.A0Y.add(str);
                }
                i10++;
            } while (i10 < length);
        }
        ArrayList parcelableArrayList = notification.extras.getParcelableArrayList("android.people.list");
        if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
            Iterator it2 = parcelableArrayList.iterator();
            while (it2.hasNext()) {
                this.A0Z.add(AbstractC125775vy.A01((Person) it2.next()));
            }
        }
        if (bundle2.containsKey("android.chronometerCountDown")) {
            boolean z4 = bundle2.getBoolean("android.chronometerCountDown");
            Bundle bundleA0G = this.A0D;
            if (bundleA0G == null) {
                bundleA0G = C18N.A0G();
                this.A0D = bundleA0G;
            }
            bundleA0G.putBoolean("android.chronometerCountDown", z4);
        }
        if (bundle2.containsKey("android.colorized")) {
            this.A0b = bundle2.getBoolean("android.colorized");
            this.A0c = true;
        }
    }

    public static CharSequence A02(CharSequence charSequence) {
        return (charSequence == null || charSequence.length() <= 5120) ? charSequence : charSequence.subSequence(0, 5120);
    }

    public static void A03(C1518078k c1518078k, int i, boolean z) {
        Notification notification = c1518078k.A08;
        int i2 = notification.flags;
        int i3 = i | i2;
        if (!z) {
            i3 = (i ^ (-1)) & i2;
        }
        notification.flags = i3;
    }

    public static void A04(C1518078k c1518078k, C273418w c273418w) {
        c1518078k.A01 = ((C78773lK) c273418w.A00.get()).A00();
    }

    public static C125745vv[] A05(Bundle[] bundleArr) {
        if (bundleArr == null) {
            return null;
        }
        int length = bundleArr.length;
        C125745vv[] c125745vvArr = new C125745vv[length];
        for (int i = 0; i < length; i++) {
            Bundle bundle = bundleArr[i];
            ArrayList<String> stringArrayList = bundle.getStringArrayList("allowedDataTypes");
            HashSet hashSetA0x = AnonymousClass001.A0x();
            if (stringArrayList != null) {
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    AbstractC93734aB.A1a(hashSetA0x, it);
                }
            }
            String string = bundle.getString("resultKey");
            c125745vvArr[i] = new C125745vv(bundle.getBundle(Location.EXTRAS), bundle.getCharSequence("label"), string, hashSetA0x, bundle.getCharSequenceArray("choices"), 0, bundle.getBoolean("allowFreeFormInput"));
        }
        return c125745vvArr;
    }

    public Notification A06() {
        Bundle bundle;
        C5VC c5vc = new C5VC(this);
        C1518078k c1518078k = c5vc.A06;
        ENQ enq = c1518078k.A0I;
        if (enq != null) {
            enq.A08(c5vc);
        }
        Notification notificationBuild = c5vc.A04.build();
        RemoteViews remoteViews = c1518078k.A0F;
        if (remoteViews != null) {
            notificationBuild.contentView = remoteViews;
        }
        if (enq != null && (bundle = notificationBuild.extras) != null) {
            enq.A05(bundle);
        }
        return notificationBuild;
    }

    public void A07(int i) {
        Notification notification = this.A08;
        notification.defaults = i;
        if ((i & 4) != 0) {
            notification.flags |= 1;
        }
    }

    public void A08(int i) {
        this.A08.icon = i;
    }

    public void A09(long j) {
        this.A08.when = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(PendingIntent pendingIntent) {
        MessengerAccountType messengerAccountType;
        HRW hrw;
        if (!(this instanceof C5V0)) {
            this.A0A = pendingIntent;
            return;
        }
        C5V0 c5v0 = (C5V0) this;
        if (pendingIntent != null) {
            C5V6 c5v6 = (C5V6) C273418w.A0D(c5v0.A05);
            MessagingNotification messagingNotification = c5v0.A07;
            if (!(messagingNotification instanceof NewMessageNotification) || ((NewMessageNotification) messagingNotification).A07 == null) {
                if (messagingNotification instanceof MissedCallNotification) {
                    MissedCallNotification missedCallNotification = (MissedCallNotification) messagingNotification;
                    hrw = (missedCallNotification.A0B == null || !((messengerAccountType = missedCallNotification.A01) == MessengerAccountType.A03 || messengerAccountType == MessengerAccountType.A08)) ? (C5VB) C273418w.A0D(c5v6.A01) : (Go6) C273418w.A0D(c5v6.A00);
                } else if ((messagingNotification instanceof MessengerGenericTincanMessage) || (((messagingNotification instanceof MessageReactionNotification) && ((MessageReactionNotification) messagingNotification).A08 != null) || ((messagingNotification instanceof MessengerCommunityChatNotification) && ((MessengerCommunityChatNotification) messagingNotification).A0G != null))) {
                }
            }
            c5v0.A0A = hrw.DM2(pendingIntent, c5v0.A01, c5v0.A02, messagingNotification, c5v0.A00);
        }
    }

    public void A0B(PendingIntent pendingIntent) {
        this.A08.deleteIntent = pendingIntent;
    }

    public void A0C(PendingIntent pendingIntent, CharSequence charSequence, int i) {
        this.A0W.add(new C125735vu(pendingIntent, charSequence, i));
    }

    public void A0D(Bitmap bitmap) {
        this.A0K = bitmap == null ? null : IconCompat.A01(bitmap);
    }

    public void A0E(Uri uri) {
        Notification notification = this.A08;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setUsage(5).build();
    }

    public void A0F(Uri uri, int i) {
        Notification notification = this.A08;
        notification.sound = uri;
        notification.audioStreamType = i;
        notification.audioAttributes = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(i).build();
    }

    public void A0G(C125735vu c125735vu) {
        if (c125735vu != null) {
            this.A0W.add(c125735vu);
        }
    }

    public void A0H(InterfaceC161677hV interfaceC161677hV) {
        interfaceC161677hV.ASw(this);
    }

    public void A0I(ENQ enq) {
        if (this.A0I != enq) {
            this.A0I = enq;
            if (enq != null) {
                enq.A09(this);
            }
        }
    }

    public void A0J(CharSequence charSequence) {
        this.A0M = A02(charSequence);
    }

    public void A0K(CharSequence charSequence) {
        this.A0N = A02(charSequence);
    }

    public void A0L(CharSequence charSequence) {
        this.A08.tickerText = A02(charSequence);
    }

    public void A0M(boolean z) {
        A03(this, 16, z);
    }

    public void A0N(boolean z) {
        A03(this, 8, z);
    }

    public C1518078k(Context context, String str) {
        this.A0W = new ArrayList();
        this.A0Z = new ArrayList();
        this.A0X = new ArrayList();
        this.A0g = true;
        this.A0e = false;
        this.A01 = 0;
        this.A06 = 0;
        this.A00 = 0;
        Notification notification = new Notification();
        this.A08 = notification;
        this.A0C = context;
        this.A0S = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.A03 = 0;
        this.A0Y = new ArrayList();
        this.A0a = true;
    }
}
