package p000X;

import android.database.Cursor;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.5zV */
/* loaded from: classes4.dex */
public final class C127475zV implements OXY {
    public OWP A03;
    public final C127415zP A04 = (C127415zP) AbstractC93754aD.A0l(99651);
    public long A01 = -1;
    public int A00 = -1;
    public TriState A02 = TriState.UNSET;

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        int i;
        C127415zP c127415zP;
        TriState triState;
        Cursor cursorA01;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n");
        sbA0k.append("  lastSetTimestamp:\t");
        sbA0k.append(String.valueOf(this.A01));
        sbA0k.append("\n");
        sbA0k.append("  lastSetValue:\t\t");
        sbA0k.append(String.valueOf(this.A00));
        sbA0k.append("\n");
        sbA0k.append("  lastSetSuccessful:\t");
        AnonymousClass001.A1H(sbA0k, this.A02);
        sbA0k.append("\n");
        sbA0k.append("  lastSetInterface:\t");
        OWP owp = this.A03;
        sbA0k.append(owp == null ? StrictModeDI.empty : AnonymousClass001.A0X(owp));
        sbA0k.append("\n");
        try {
            c127415zP = this.A04;
            triState = c127415zP.A02;
            if (triState == TriState.UNSET) {
                triState = C127415zP.A00(c127415zP) ? TriState.YES : TriState.NO;
                c127415zP.A02 = triState;
            }
        } catch (SecurityException unused) {
            i = -10;
        }
        if (triState != TriState.NO && (cursorA01 = C09J.A01(c127415zP.A00.getContentResolver(), AbstractC93734aB.A0F("content://com.sec.badge/apps"), StringFormatUtil.formatStrLocaleSafe("%s=? AND %s=?", "package", "class"), null, null, new String[]{c127415zP.A06, c127415zP.A05}, -1095892614)) != null) {
            try {
                i = cursorA01.moveToNext() ? cursorA01.getInt(3) : -1;
                cursorA01.close();
                if (i != -1) {
                    sbA0k.append("  samsungLauncherValue:\t");
                    sbA0k.append(String.valueOf(i));
                    sbA0k.append("\n");
                }
            } catch (Throwable th) {
                cursorA01.close();
                throw th;
            }
        }
        return ImmutableMap.m424of((Object) "LauncherBadgesInfo", (Object) sbA0k.toString());
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return "LauncherBadgesBugReport";
    }
}
