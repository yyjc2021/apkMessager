package p000X;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Random;

/* loaded from: classes7.dex */
public final class GS3 {
    public final C273418w A00 = C273518x.A00(98377);
    public final C273418w A01 = C273518x.A00(82921);
    public final Random A03 = new Random();
    public final C273418w A02 = C273518x.A00(100476);

    public static final Notification.BubbleMetadata A00(Notification notification) {
        Notification.BubbleMetadata.Builder builder;
        Notification.BubbleMetadata bubbleMetadata = notification.getBubbleMetadata();
        if (bubbleMetadata == null) {
            throw AnonymousClass001.A0P("A notification showing as a bubble cannot have a null BubbleMetadata attached.");
        }
        String shortcutId = bubbleMetadata.getShortcutId();
        if (shortcutId != null && shortcutId.length() != 0) {
            String shortcutId2 = bubbleMetadata.getShortcutId();
            C24750yX.A0F(shortcutId2);
            builder = new Notification.BubbleMetadata.Builder(shortcutId2);
        } else {
            if (bubbleMetadata.getIntent() == null) {
                throw AnonymousClass001.A0P(AbstractC93724aA.A00(597));
            }
            if (bubbleMetadata.getIcon() == null) {
                throw AnonymousClass001.A0P("BubbleMetadata#getIcon() cannot be null when BubbleMetadata#getShortcutId() is null or empty");
            }
            PendingIntent intent = bubbleMetadata.getIntent();
            C24750yX.A0F(intent);
            Icon icon = bubbleMetadata.getIcon();
            C24750yX.A0F(icon);
            builder = new Notification.BubbleMetadata.Builder(intent, icon);
        }
        Notification.BubbleMetadata bubbleMetadataBuild = builder.setDesiredHeight(bubbleMetadata.getDesiredHeight()).setDeleteIntent(bubbleMetadata.getDeleteIntent()).setAutoExpandBubble(true).setSuppressNotification(true).build();
        C24750yX.A0C(bubbleMetadataBuild);
        return bubbleMetadataBuild;
    }

    private final PendingIntent A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C273418w.A0G(this.A01);
        try {
            C072409y c072409yA0d = ECI.A0d(context, GPT.A01(fbUserSession, threadKey));
            c072409yA0d.A0A();
            c072409yA0d.A08();
            return c072409yA0d.A01(context, this.A03.nextInt(), 134217728);
        } catch (SecurityException e) {
            ((C5RE) C273418w.A0D(this.A02)).A00(fbUserSession, null, "bubbleMetadataFactory createIntent", null, null, e.getMessage());
            return null;
        }
    }

    private final PendingIntent A02(Context context, ThreadKey threadKey) {
        Intent intentPutExtra = AnonymousClass001.A08(((C104894vt) C273418w.A0D(((GPT) C273418w.A0D(this.A01)).A00)).A01(AbstractC165597oP.A00(275))).putExtra(AbstractC165597oP.A00(314), threadKey);
        C24750yX.A0C(intentPutExtra);
        try {
            C072409y c072409yA0d = ECI.A0d(context, intentPutExtra);
            c072409yA0d.A0A();
            return c072409yA0d.A02(context, this.A03.nextInt(), 134217728);
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0053 A[PHI: r1
      0x0053: PHI (r1v6 int) = (r1v5 int), (r1v7 int) binds: [B:61:0x0026, B:63:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final GB6 A03(Context context, Bitmap bitmap, FbUserSession fbUserSession, GS3 gs3, C63y c63y) throws PackageManager.NameNotFoundException {
        IconCompat iconCompatA01;
        Resources resourcesForApplication;
        ThreadKey threadKey = c63y.A03;
        PendingIntent pendingIntentA01 = gs3.A01(context, fbUserSession, threadKey);
        if (pendingIntentA01 == null) {
            return null;
        }
        Person person = c63y.A01;
        if (person == null || person.getIcon() == null) {
            iconCompatA01 = ((C41682Jlh) C273418w.A0D(gs3.A00)).A01(context, bitmap);
        } else {
            Icon icon = person.getIcon();
            C24750yX.A0F(icon);
            C06D.A02(icon);
            int type = icon.getType();
            if (type != 2) {
                int i = 4;
                if (type != 4) {
                    i = 6;
                    if (type != 6) {
                        iconCompatA01 = new IconCompat(-1);
                        iconCompatA01.A06 = icon;
                    } else {
                        Uri uri = icon.getUri();
                        if (uri == null) {
                            throw new NullPointerException();
                        }
                        String string = uri.toString();
                        if (string == null) {
                            throw new NullPointerException();
                        }
                        iconCompatA01 = new IconCompat(i);
                        iconCompatA01.A06 = string;
                    }
                }
            } else {
                String resPackage = icon.getResPackage();
                try {
                    if ("android".equals(resPackage)) {
                        resourcesForApplication = Resources.getSystem();
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        resourcesForApplication = null;
                        try {
                            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(resPackage, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                            if (applicationInfo != null) {
                                resourcesForApplication = packageManager.getResourcesForApplication(applicationInfo);
                            }
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.e("IconCompat", String.format("Unable to find pkg=%s for icon", resPackage), e);
                        }
                    }
                    iconCompatA01 = IconCompat.A00(resourcesForApplication, resPackage, icon.getResId());
                } catch (Resources.NotFoundException unused) {
                    throw AnonymousClass001.A0L(AbstractC93724aA.A00(726));
                }
            }
        }
        GB6 gb6 = new GB6();
        if (gb6.A06 != null) {
            throw AnonymousClass001.A0P("Created as a shortcut bubble, cannot set a PendingIntent. Consider using BubbleMetadata.Builder(PendingIntent,Icon) instead.");
        }
        gb6.A04 = pendingIntentA01;
        gb6.A00 = Math.max(Integer.MAX_VALUE, 0);
        gb6.A01 = 0;
        gb6.A05 = iconCompatA01;
        gb6.A03 = gs3.A02(context, threadKey);
        return gb6;
    }

    public final Notification.BubbleMetadata A04(Notification notification, Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        PendingIntent pendingIntentA02;
        Notification.BubbleMetadata.Builder builder;
        Notification.BubbleMetadata bubbleMetadata = notification.getBubbleMetadata();
        if (bubbleMetadata == null) {
            throw AnonymousClass001.A0P("A notification showing as a bubble cannot have a null BubbleMetadata attached.");
        }
        PendingIntent pendingIntentA01 = A01(context, fbUserSession, threadKey);
        if (pendingIntentA01 == null || (pendingIntentA02 = A02(context, threadKey)) == null) {
            return null;
        }
        String shortcutId = bubbleMetadata.getShortcutId();
        if (shortcutId == null || shortcutId.length() == 0) {
            Icon icon = bubbleMetadata.getIcon();
            if (icon == null) {
                throw AnonymousClass001.A0P("BubbleMetadata#getIcon() cannot be null when BubbleMetadata#getShortcutId() is null or empty");
            }
            builder = new Notification.BubbleMetadata.Builder(pendingIntentA01, icon);
        } else {
            builder = new Notification.BubbleMetadata.Builder(shortcutId).setIntent(pendingIntentA01);
            C24750yX.A0F(builder);
        }
        return builder.setDesiredHeight(bubbleMetadata.getDesiredHeight()).setDeleteIntent(pendingIntentA02).setAutoExpandBubble(true).setSuppressNotification(true).build();
    }
}
