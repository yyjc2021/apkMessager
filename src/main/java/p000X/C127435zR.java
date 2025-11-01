package p000X;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.google.common.collect.ImmutableSet;
import java.net.URISyntaxException;

/* renamed from: X.5zR */
/* loaded from: classes4.dex */
public final class C127435zR implements OWP {
    public float A00;
    public Context A01;
    public PackageManager A02;
    public C127425zQ A03;
    public TriState A04;
    public C1Ae A05;
    public C273418w A06;
    public String A07;
    public String A08;

    @Override // p000X.OWP
    public String AYw() {
        return "HtcLauncherBadgesInterface";
    }

    @Override // p000X.OWP
    public TriState Cwd(FbUserSession fbUserSession, int i) {
        boolean z;
        TriState triState = this.A04;
        TriState triState2 = TriState.UNSET;
        if (triState == triState2) {
            if (C127425zQ.A00(this.A03).getPackageName().equals("com.htc.launcher")) {
                this.A00 = 5.0f;
                z = true;
            } else {
                z = false;
            }
            triState = z ? TriState.YES : TriState.NO;
            this.A04 = triState;
        }
        TriState triState3 = TriState.NO;
        if (triState == triState3) {
            return triState3;
        }
        try {
            String str = this.A08;
            ComponentName componentName = new ComponentName(str, this.A07);
            float f = this.A00;
            if (f >= 4.0f && f < 5.0f) {
                Intent intentA08 = AnonymousClass001.A08("com.htc.launcher.action.UPDATE_SHORTCUT");
                intentA08.setFlags(16);
                intentA08.putExtra("packagename", str);
                intentA08.putExtra("count", i);
                Context context = this.A01;
                context.sendBroadcast(intentA08);
                ContentResolver contentResolver = this.A01.getContentResolver();
                C1F6 c1f6 = new C1F6();
                Cursor cursor = null;
                try {
                    String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s LIKE ?", "intent");
                    String str2 = this.A08;
                    Cursor cursorA01 = C09J.A01(contentResolver, C0C4.A04("content://com.htc.launcher.settings/favorites"), strLocaleSafe, null, new String[]{"_id", "intent"}, new String[]{AbstractC10760Rg.A0O(str2, '%', '%')}, -333273472);
                    if (cursorA01 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int columnIndex = cursorA01.getColumnIndex("_id");
                    int columnIndex2 = cursorA01.getColumnIndex("intent");
                    cursorA01.moveToFirst();
                    while (!cursorA01.isAfterLast()) {
                        String string = cursorA01.getString(columnIndex2);
                        if (string == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        try {
                            ComponentName component = Intent.parseUri(string, 0).getComponent();
                            if (component != null && C24750yX.areEqual(str2, component.getPackageName()) && C24750yX.areEqual(this.A07, component.getClassName())) {
                                c1f6.A08(Integer.valueOf(cursorA01.getInt(columnIndex)));
                            }
                            cursorA01.moveToNext();
                        } catch (NullPointerException | URISyntaxException unused) {
                            cursorA01.moveToNext();
                        }
                    }
                    cursorA01.close();
                    ImmutableSet immutableSetBuild = c1f6.build();
                    C24750yX.A0C(immutableSetBuild);
                    C4GG c4ggA0e = C18N.A0e(immutableSetBuild);
                    while (c4ggA0e.hasNext()) {
                        Integer num = (Integer) c4ggA0e.next();
                        Intent intentA082 = AnonymousClass001.A08("com.htc.launcher.action.UPDATE_SHORTCUT");
                        intentA082.setFlags(16);
                        intentA082.putExtra("packagename", str);
                        intentA082.putExtra("favorite_item_id", num.intValue());
                        intentA082.putExtra("selectArgs", new String[]{StringFormatUtil.formatStrLocaleSafe("%%%%s%%", componentName.flattenToShortString())});
                        intentA082.putExtra("count", i);
                        context.sendBroadcast(intentA082);
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    throw th;
                }
            } else if (f >= 5.0f) {
                Intent intentA083 = AnonymousClass001.A08("com.htc.launcher.action.SET_NOTIFICATION");
                intentA083.setPackage("com.htc.launcher");
                intentA083.setFlags(16);
                intentA083.putExtra("com.htc.launcher.extra.COMPONENT", componentName.flattenToShortString());
                intentA083.putExtra("com.htc.launcher.extra.COUNT", i);
                this.A01.sendBroadcast(intentA083);
            }
            return triState2;
        } catch (Exception e) {
            C273418w.A06(this.A06).softReport(C127435zR.class.getName(), "unexpected exception", e);
            this.A04 = triState3;
            return triState3;
        }
    }
}
