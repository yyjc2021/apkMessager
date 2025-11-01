package com.facebook.analytics;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC44809L6o;
import p000X.C19p;
import p000X.C1BN;
import p000X.C272118f;
import p000X.C32051Xu;
import p000X.C4GG;
import p000X.C86153zj;
import p000X.InterfaceC90234Iy;

/* loaded from: classes3.dex */
public final class NetworkDataCategorizer {
    public ImmutableMap A01;
    public ImmutableMap A02;
    public final FbSharedPreferences A03 = (FbSharedPreferences) C272118f.A01(65663);
    public final Set A04 = C272118f.A02(105);
    public long A00 = 0;

    @NeverInline
    public NetworkDataCategorizer() {
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized String A00(URI uri) {
        String strA00;
        if (this.A01 == null || this.A02 == null || SystemClock.uptimeMillis() - this.A00 > 43200000) {
            this.A00 = SystemClock.uptimeMillis();
            ImmutableMap.Builder builder = new ImmutableMap.Builder();
            ImmutableMap.Builder builder2 = new ImmutableMap.Builder();
            for (C86153zj c86153zj : this.A04) {
                builder.put("https://b-www.facebook.com/mobile/orca_android_crash_logs/", "crash_report");
                C32051Xu c32051Xu = c86153zj.A00;
                C86153zj.A01(c32051Xu.A01(), builder);
                C86153zj.A01(c32051Xu.A00(), builder);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                builder2.put(C86153zj.A00(c86153zj, "photos"), "photo_upload");
                builder2.put(C86153zj.A00(c86153zj, "message_images"), "photo_upload");
                builder2.put(Pattern.compile(AbstractC10760Rg.A0Z(Pattern.quote(c32051Xu.A01().AqX().toString()), Pattern.quote("/messagevideoattachment"))), "video_upload");
            }
            this.A01 = builder.build();
            this.A02 = builder2.build();
        }
        String string = uri.toString();
        C4GG it = this.A02.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Matcher matcher = ((Pattern) entry.getKey()).matcher(string);
                if (matcher != null && matcher.matches()) {
                    strA00 = (String) entry.getValue();
                    break;
                }
            } else {
                C4GG it2 = this.A01.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        if (string.startsWith((String) entry2.getKey())) {
                            strA00 = (String) entry2.getValue();
                            break;
                        }
                    } else {
                        String authority = uri.getAuthority();
                        if (authority != null && (authority.contains("fbcdn") || authority.contains("fbstatic"))) {
                            strA00 = "cdn";
                        } else if (authority == null || !authority.contains("fbexternal")) {
                            String host = uri.getHost();
                            if (host != null) {
                                boolean z = host.endsWith(".facebook.com");
                                if (z) {
                                    strA00 = "other_fb";
                                } else {
                                    uri.toString();
                                    strA00 = AbstractC44809L6o.A00(72);
                                }
                            }
                        } else {
                            strA00 = "cdn_external";
                        }
                    }
                }
            }
        }
        return strA00;
    }
}
