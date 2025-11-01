package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import com.google.firebase.iid.zzm;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.1ib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36921ib {
    public static int A06;
    public static PendingIntent A07;
    public Messenger A00;
    public zzm A01;
    public Messenger A02;
    public final Context A03;
    public final C0SJ A04 = new C0SJ(0);
    public final C34161dT A05;

    public C36921ib(Context context, C34161dT c34161dT) {
        this.A03 = context;
        this.A05 = c34161dT;
        final Looper mainLooper = Looper.getMainLooper();
        this.A02 = new Messenger(new HandlerC65892yd(mainLooper) { // from class: X.1ic
            /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
            @Override // android.os.Handler
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void handleMessage(Message message) {
                String str;
                String strA0H;
                String strGroup;
                Bundle extras;
                C36921ib c36921ib = this;
                if (message != null) {
                    Object obj = message.obj;
                    if (obj instanceof Intent) {
                        Intent intent = (Intent) obj;
                        intent.setExtrasClassLoader(new ClassLoader() { // from class: X.38X
                            @Override // java.lang.ClassLoader
                            public final Class loadClass(String str2, boolean z) {
                                return "com.google.android.gms.iid.MessengerCompat".equals(str2) ? zzm.class : super.loadClass(str2, z);
                            }
                        });
                        if (intent.hasExtra("google.messenger")) {
                            Parcelable parcelableExtra = intent.getParcelableExtra("google.messenger");
                            if (parcelableExtra instanceof zzm) {
                                c36921ib.A01 = (zzm) parcelableExtra;
                            }
                            if (parcelableExtra instanceof Messenger) {
                                c36921ib.A00 = (Messenger) parcelableExtra;
                            }
                        }
                        Intent intent2 = (Intent) message.obj;
                        String action = intent2.getAction();
                        if ("com.google.android.c2dm.intent.REGISTRATION".equals(action)) {
                            String strA00 = AbstractC76793hO.A00(633);
                            action = intent2.getStringExtra(strA00);
                            if (action == null) {
                                action = intent2.getStringExtra("unregistered");
                            }
                            if (action == null) {
                                String stringExtra = intent2.getStringExtra("error");
                                str = "FirebaseInstanceId";
                                if (stringExtra == null) {
                                    String strValueOf = String.valueOf(intent2.getExtras());
                                    strA0H = C18P.A0n("Unexpected response, no error or registration id ", strValueOf, AnonymousClass001.A0l(C18O.A04(strValueOf) + 49));
                                } else {
                                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                                        String.valueOf(stringExtra);
                                    }
                                    if (!stringExtra.startsWith("|")) {
                                        C0SJ c0sj = c36921ib.A04;
                                        synchronized (c0sj) {
                                            for (int i = 0; i < c0sj.size(); i++) {
                                                C36921ib.A01(intent2.getExtras(), c36921ib, (String) c0sj.A04(i));
                                            }
                                        }
                                        return;
                                    }
                                    String[] strArrSplit = stringExtra.split("\\|");
                                    if (strArrSplit.length <= 2 || !"ID".equals(strArrSplit[1])) {
                                        strA0H = C18Q.A0H("Unexpected structured response ", stringExtra);
                                    } else {
                                        strGroup = strArrSplit[2];
                                        String strSubstring = strArrSplit[3];
                                        if (strSubstring.startsWith(":")) {
                                            strSubstring = strSubstring.substring(1);
                                        }
                                        extras = intent2.putExtra("error", strSubstring).getExtras();
                                    }
                                }
                            } else {
                                Matcher matcher = Pattern.compile("\\|ID\\|([^|]+)\\|:?+(.*)").matcher(action);
                                if (matcher.matches()) {
                                    strGroup = matcher.group(1);
                                    String strGroup2 = matcher.group(2);
                                    extras = intent2.getExtras();
                                    extras.putString(strA00, strGroup2);
                                }
                            }
                            C36921ib.A01(extras, c36921ib, strGroup);
                            return;
                        }
                        if (Log.isLoggable("FirebaseInstanceId", 3)) {
                            String.valueOf(action);
                            return;
                        }
                        return;
                    }
                    str = "FirebaseInstanceId";
                    strA0H = "Dropping invalid message";
                }
                Log.w(str, strA0H);
            }
        });
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:60:0x00f4
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static final android.os.Bundle A00(android.os.Bundle r10, p000X.C36921ib r11) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C36921ib.A00(android.os.Bundle, X.1ib):android.os.Bundle");
    }

    public static final void A01(Bundle bundle, C36921ib c36921ib, String str) {
        C0SJ c0sj = c36921ib.A04;
        synchronized (c0sj) {
            AnonymousClass415 anonymousClass415 = (AnonymousClass415) c0sj.remove(str);
            if (anonymousClass415 == null) {
                Log.w("FirebaseInstanceId", C18Q.A0H("Missing callback for ", str));
            } else {
                anonymousClass415.A02(bundle);
            }
        }
    }
}
