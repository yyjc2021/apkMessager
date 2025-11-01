package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Gls, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35178Gls implements InterfaceC30073E7k {
    public final /* synthetic */ long A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C45611zV A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public C35178Gls(Context context, FbUserSession fbUserSession, C45611zV c45611zV, String str, long j, boolean z) {
        this.A03 = c45611zV;
        this.A02 = fbUserSession;
        this.A01 = context;
        this.A04 = str;
        this.A05 = z;
        this.A00 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a3 A[Catch: ActivityNotFoundException -> 0x0160, TRY_ENTER, TryCatch #0 {ActivityNotFoundException -> 0x0160, blocks: (B:35:0x00a3, B:37:0x00be, B:39:0x00d4, B:40:0x00da, B:45:0x0117, B:47:0x0136, B:48:0x013a, B:50:0x0150, B:52:0x0158, B:43:0x010f, B:36:0x00ad), top: B:58:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad A[Catch: ActivityNotFoundException -> 0x0160, TryCatch #0 {ActivityNotFoundException -> 0x0160, blocks: (B:35:0x00a3, B:37:0x00be, B:39:0x00d4, B:40:0x00da, B:45:0x0117, B:47:0x0136, B:48:0x013a, B:50:0x0150, B:52:0x0158, B:43:0x010f, B:36:0x00ad), top: B:58:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4 A[Catch: ActivityNotFoundException -> 0x0160, TryCatch #0 {ActivityNotFoundException -> 0x0160, blocks: (B:35:0x00a3, B:37:0x00be, B:39:0x00d4, B:40:0x00da, B:45:0x0117, B:47:0x0136, B:48:0x013a, B:50:0x0150, B:52:0x0158, B:43:0x010f, B:36:0x00ad), top: B:58:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010f A[Catch: ActivityNotFoundException -> 0x0160, TryCatch #0 {ActivityNotFoundException -> 0x0160, blocks: (B:35:0x00a3, B:37:0x00be, B:39:0x00d4, B:40:0x00da, B:45:0x0117, B:47:0x0136, B:48:0x013a, B:50:0x0150, B:52:0x0158, B:43:0x010f, B:36:0x00ad), top: B:58:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0136 A[Catch: ActivityNotFoundException -> 0x0160, TryCatch #0 {ActivityNotFoundException -> 0x0160, blocks: (B:35:0x00a3, B:37:0x00be, B:39:0x00d4, B:40:0x00da, B:45:0x0117, B:47:0x0136, B:48:0x013a, B:50:0x0150, B:52:0x0158, B:43:0x010f, B:36:0x00ad), top: B:58:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0150 A[Catch: ActivityNotFoundException -> 0x0160, TryCatch #0 {ActivityNotFoundException -> 0x0160, blocks: (B:35:0x00a3, B:37:0x00be, B:39:0x00d4, B:40:0x00da, B:45:0x0117, B:47:0x0136, B:48:0x013a, B:50:0x0150, B:52:0x0158, B:43:0x010f, B:36:0x00ad), top: B:58:0x008d }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0158 A[Catch: ActivityNotFoundException -> 0x0160, TryCatch #0 {ActivityNotFoundException -> 0x0160, blocks: (B:35:0x00a3, B:37:0x00be, B:39:0x00d4, B:40:0x00da, B:45:0x0117, B:47:0x0136, B:48:0x013a, B:50:0x0150, B:52:0x0158, B:43:0x010f, B:36:0x00ad), top: B:58:0x008d }] */
    @Override // p000X.InterfaceC30073E7k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CVg(List list) {
        String str;
        String strA03;
        boolean zA0B;
        C24750yX.A0G(list, 0);
        C45611zV c45611zV = this.A03;
        FbUserSession fbUserSession = this.A02;
        Context context = this.A01;
        String str2 = this.A04;
        boolean z = this.A05;
        long j = this.A00;
        String str3 = ((FbUserSessionImpl) fbUserSession).A00;
        ImmutableList immutableList = C45611zV.A0A;
        if (!list.isEmpty()) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) it.next();
                ImmutableList immutableList2 = C45611zV.A0A;
                String str4 = firstPartySsoSessionInfo.A04.A03;
                if (immutableList2.contains(str4) && C24750yX.areEqual(str3, firstPartySsoSessionInfo.A08)) {
                    C24750yX.A0B(str4);
                    arrayListA0t.add(str4);
                }
            }
            if (!arrayListA0t.isEmpty()) {
                boolean zContains = arrayListA0t.contains("com.facebook.lite");
                if (!arrayListA0t.contains("com.facebook.katana")) {
                    boolean z2 = arrayListA0t.contains("com.facebook.wakizashi");
                    C0FM c0fmA0D = C09a.A00().A0D();
                    if (j != 0) {
                        if (zContains) {
                            if (z2) {
                                str = C45611zV.A08(context, j) ? "fblite" : "fb";
                                C24750yX.A0F(c0fmA0D);
                            } else {
                                C24750yX.A0F(c0fmA0D);
                                str = "fblite";
                            }
                        } else if (z2) {
                            C24750yX.A0F(c0fmA0D);
                            str = "fb";
                        }
                        try {
                            if (z) {
                                strA03 = StringFormatUtil.formatStrLocaleSafe("%s://profile/%s", str, str2);
                                C24750yX.A0F(strA03);
                            } else {
                                strA03 = C24750yX.A03(new G1X(str2, "messenger").A00.build());
                            }
                            Intent intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(strA03));
                            C45611zV.A07(context, intent);
                            intent.putExtra(C18M.A00(1208), !z ? AbstractC34255GEz.A00(C0RG.A0D) : AbstractC34255GEz.A00(C0RG.A0B));
                            String strA00 = C7Zk.A00(intent);
                            C45651zZ c45651zZA00 = C45611zV.A00(c45611zV);
                            C45651zZ.A02(c45651zZA00, C0RG.A0V, C0RG.A0C, strA00, C18M.A00(192), c45651zZA00.A02);
                            Intent intent2 = C18N.A1X(((C32652FTm) C1C7.A02(null, fbUserSession, 101209)).A00, 72342504988549966L) ? intent : null;
                            G9P g9pA01 = C45611zV.A01(c45611zV);
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("maybeLaunchProfileInFbApp. isPage: ");
                            sbA0k.append(z);
                            sbA0k.append(", intent: ");
                            sbA0k.append(intent2);
                            sbA0k.append(", uri: ");
                            g9pA01.A00("DeepLinkLauncher", AnonymousClass001.A0e(intent2 != null ? intent2.getDataString() : null, sbA0k));
                            C45611zV.A00(c45611zV).A09(C0RG.A0j);
                            zA0B = c0fmA0D.A0B(context, intent);
                            if (zA0B) {
                                C45611zV.A00(c45611zV).A06();
                                return zA0B;
                            }
                            C45611zV.A00(c45611zV).A08();
                            return zA0B;
                        } catch (ActivityNotFoundException e) {
                            AbstractC19000nL.A05("DeepLinkLauncher", e, "ActivityNotFoundException when launching profile in FB app");
                            return false;
                        }
                    }
                    if (zContains) {
                    }
                    if (z) {
                    }
                    Intent intent3 = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H(strA03));
                    C45611zV.A07(context, intent3);
                    intent3.putExtra(C18M.A00(1208), !z ? AbstractC34255GEz.A00(C0RG.A0D) : AbstractC34255GEz.A00(C0RG.A0B));
                    String strA002 = C7Zk.A00(intent3);
                    C45651zZ c45651zZA002 = C45611zV.A00(c45611zV);
                    C45651zZ.A02(c45651zZA002, C0RG.A0V, C0RG.A0C, strA002, C18M.A00(192), c45651zZA002.A02);
                    if (C18N.A1X(((C32652FTm) C1C7.A02(null, fbUserSession, 101209)).A00, 72342504988549966L)) {
                    }
                    G9P g9pA012 = C45611zV.A01(c45611zV);
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("maybeLaunchProfileInFbApp. isPage: ");
                    sbA0k2.append(z);
                    sbA0k2.append(", intent: ");
                    sbA0k2.append(intent2);
                    sbA0k2.append(", uri: ");
                    g9pA012.A00("DeepLinkLauncher", AnonymousClass001.A0e(intent2 != null ? intent2.getDataString() : null, sbA0k2));
                    C45611zV.A00(c45611zV).A09(C0RG.A0j);
                    zA0B = c0fmA0D.A0B(context, intent3);
                    if (zA0B) {
                    }
                }
            }
        }
        return false;
    }
}
