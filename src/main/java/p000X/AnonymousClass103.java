package p000X;

import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.103, reason: invalid class name */
/* loaded from: classes.dex */
public class AnonymousClass103 {
    public AnonymousClass119 A08;
    public ComponentName A03 = null;
    public String A0B = null;
    public String A0A = null;
    public Uri A06 = null;
    public String A0C = null;
    public Rect A05 = null;
    public Intent A04 = null;
    public ClipData A02 = null;
    public Bundle A07 = null;
    public final Set A0E = AnonymousClass001.A0x();
    public AbstractC18500mL A09 = null;
    public int A00 = 0;
    public long A01 = 0;
    public boolean A0D = false;

    public static int A00(AnonymousClass103 anonymousClass103, int i) {
        int i2;
        if (AnonymousClass001.A1N(((8 & anonymousClass103.A01) > 0L ? 1 : ((8 & anonymousClass103.A01) == 0L ? 0 : -1)))) {
            i &= -67108865;
            if (Build.VERSION.SDK_INT <= 30) {
                return i;
            }
            i2 = 33554432;
        } else {
            if (Build.VERSION.SDK_INT > 30) {
                i &= -33554433;
            }
            i2 = 67108864;
        }
        return i | i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent A04(Context context) {
        String packageName;
        AnonymousClass119 anonymousClass119;
        Intent intent = new Intent();
        intent.setComponent(this.A03);
        intent.setFlags(this.A00);
        if (this.A0D) {
            intent.setComponent(new ComponentName(context, "com.facebook.invalid_class.f4c3b00c"));
            packageName = context.getPackageName();
        } else {
            intent.setAction(this.A0A);
            intent.setDataAndType(this.A06, this.A0C);
            intent.setSourceBounds(this.A05);
            intent.setSelector(this.A04);
            intent.setClipData(this.A02);
            Iterator it = this.A0E.iterator();
            while (it.hasNext()) {
                intent.addCategory(AnonymousClass001.A0h(it));
            }
            if (this.A07 != null) {
                intent.setExtrasClassLoader(context.getClassLoader());
                intent.putExtras(this.A07);
            }
            AbstractC18500mL abstractC18500mL = this.A09;
            if (abstractC18500mL != null && !abstractC18500mL.A01(this.A06)) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("SecurePendingIntent UriFilter fails. Data: ");
                String strA0b = AnonymousClass001.A0b(this.A06, sbA0k);
                AnonymousClass119 anonymousClass1192 = this.A08;
                if (anonymousClass1192 == null) {
                    throw AnonymousClass001.A0L("Please set reporter for SecurePendingIntent library");
                }
                anonymousClass1192.CqO(strA0b);
            }
            long j = this.A01;
            if ((1 & j) != 0) {
                if ((4 & j) == 0) {
                    String packageName2 = this.A0B;
                    if (packageName2 == null) {
                        packageName2 = context.getPackageName();
                        this.A0B = packageName2;
                    }
                    intent.setPackage(packageName2);
                    if ((2 & this.A01) == 0) {
                        if (intent.getAction() != null || intent.getAction().startsWith("android")) {
                            if (intent.getCategories() == null && !intent.getCategories().isEmpty()) {
                                return intent;
                            }
                            anonymousClass119 = this.A08;
                            if (anonymousClass119 != null) {
                                throw AnonymousClass001.A0L("Please set reporter for SecurePendingIntent library");
                            }
                            anonymousClass119.CqO("SecurePendingIntent is configured to allow implicit intent with either customized action or categories");
                            return intent;
                        }
                    } else if (!this.A0B.equals(context.getPackageName())) {
                        AnonymousClass119 anonymousClass1193 = this.A08;
                        if (anonymousClass1193 == null) {
                            throw AnonymousClass001.A0L("Please set reporter for SecurePendingIntent library");
                        }
                        anonymousClass1193.CqO("SecurePendingIntent is configured to allow only implicit intent going to the same app, but detected intent for a different app.");
                        if (intent.getAction() != null) {
                        }
                        if (intent.getCategories() == null) {
                        }
                        anonymousClass119 = this.A08;
                        if (anonymousClass119 != null) {
                        }
                    }
                }
                return intent;
            }
            if (intent.getComponent() == null) {
                throw AnonymousClass001.A0V("Must generate PendingIntent based on an explicit intent.");
            }
            packageName = intent.getComponent().getPackageName();
        }
        intent.setPackage(packageName);
        return intent;
    }

    public void A06(Bundle bundle, ClassLoader classLoader) {
        Bundle bundle2 = this.A07;
        if (bundle2 == null) {
            bundle2 = new Bundle();
            this.A07 = bundle2;
        }
        if (classLoader != null) {
            bundle2.setClassLoader(classLoader);
        }
        this.A07.putAll(bundle);
    }

    public void A07(AbstractC18500mL abstractC18500mL) {
        if (abstractC18500mL == null || abstractC18500mL.A00()) {
            throw AnonymousClass001.A0L("SecurePendingIntent is configured to allow UNSAFE implicit intent and needs to define NON-EMPTY UriFilter for data.");
        }
        this.A09 = abstractC18500mL;
    }

    public PendingIntent A01(Context context, int i, int i2) {
        return PendingIntent.getActivity(context, i, A04(context), A00(this, i2));
    }

    public PendingIntent A02(Context context, int i, int i2) {
        return PendingIntent.getBroadcast(context, i, A04(context), A00(this, i2));
    }

    public PendingIntent A03(Context context, int i, int i2) {
        return PendingIntent.getService(context, i, A04(context), A00(this, i2));
    }

    public void A05(Intent intent, ClassLoader classLoader) {
        this.A03 = intent.getComponent();
        this.A0A = intent.getAction();
        this.A06 = intent.getData();
        this.A0C = intent.getType();
        this.A05 = intent.getSourceBounds();
        this.A04 = intent.getSelector();
        this.A02 = intent.getClipData();
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            this.A0E.addAll(categories);
        }
        this.A00 = intent.getFlags();
        if (intent.getExtras() != null) {
            if (classLoader != null) {
                intent.setExtrasClassLoader(classLoader);
            }
            A06(intent.getExtras(), classLoader);
        }
    }
}
