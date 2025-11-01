package p000X;

import android.content.Intent;
import android.net.Uri;
import android.util.LruCache;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.5or */
/* loaded from: classes4.dex */
public final class C122035or {
    public static Intent A00() {
        return C18Q.A07("fb-messenger://settings");
    }

    public static Intent A01(C273418w c273418w, ThreadKey threadKey) {
        return ((C122035or) c273418w.A00.get()).A05(threadKey, EnumC28021Bz.A1o);
    }

    public static Uri A02(String str, String str2, String str3, String str4) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC76793hO.A00(474));
        sbA0k.append("/");
        sbA0k.append(str);
        if (!str2.isEmpty()) {
            sbA0k.append("/");
            sbA0k.append(str2);
        }
        if (!str3.isEmpty()) {
            sbA0k.append("/");
            sbA0k.append(str3);
        }
        if (!AbstractC29281Ij.A0A(str4)) {
            sbA0k.append("?montage_reactions=");
            sbA0k.append(str4);
        }
        return AbstractC93734aB.A0H(sbA0k.toString());
    }

    public Intent A03() {
        return new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H("fb-messenger://threads"));
    }

    public Intent A04(ThreadKey threadKey) {
        Intent intent = new Intent("com.facebook.orca.notify.SECURE_VIEW");
        intent.setData(A09(threadKey));
        if (ThreadKey.A0o(threadKey)) {
            intent.putExtra(C18M.A00(114), threadKey.toString());
        }
        return intent;
    }

    public Intent A05(ThreadKey threadKey, EnumC28021Bz enumC28021Bz) {
        Intent intentA04 = A04(threadKey);
        if (enumC28021Bz != null) {
            intentA04.putExtra("extra_thread_view_source", enumC28021Bz);
        }
        return intentA04;
    }

    public Intent A06(ThreadKey threadKey, String str, String str2, String str3) {
        Uri.Builder builderA07 = AbstractC93764aE.A07(str2, str);
        AbstractC93764aE.A0n(builderA07, "threadkey", threadKey.toString(), str3);
        return AbstractC93754aD.A0D(builderA07, "com.facebook.orca.notify.SECURE_VIEW");
    }

    public Intent A07(String str) {
        Intent intent = new Intent("android.intent.action.VIEW", AbstractC93734aB.A0H("fb-messenger://threads"));
        intent.putExtra("show_inbox", true);
        intent.putExtra(AbstractC76793hO.A00(591), str);
        intent.putExtra("extra_thread_view_source", EnumC28021Bz.A1o);
        return intent;
    }

    public Intent A08(String str, String str2, String str3) {
        Uri.Builder builderA07 = AbstractC93764aE.A07(str2, str);
        if (str3 != null && !str3.isEmpty()) {
            builderA07.appendQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE, str3);
        }
        return new Intent("android.intent.action.VIEW", builderA07.build());
    }

    public Uri A09(ThreadKey threadKey) {
        String strLocaleSafe;
        String str;
        long j;
        Object string;
        String string2;
        String str2;
        if (ThreadKey.A0q(threadKey)) {
            return A0A(Long.toString(threadKey.A02));
        }
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 == C2M9.A0Q) {
            string2 = Long.toString(threadKey.A02);
            str2 = "fb-messenger://user/%s/phone";
        } else if (threadKey.A13()) {
            string2 = Long.toString(threadKey.A02);
            str2 = "fb-messenger://user/%s/bot";
        } else {
            if (!ThreadKey.A0m(threadKey)) {
                if (ThreadKey.A0s(threadKey)) {
                    str = "fb-messenger://optimistic/%s";
                    string = Long.toString(threadKey.A03);
                } else {
                    if (c2m9 == C2M9.A01) {
                        str = "fb-messenger://advanced_crypto_group//%s";
                    } else if (c2m9 == C2M9.A02) {
                        str = "fb-messenger://advanced_crypto_one_to_one//%s";
                    } else if (c2m9 == C2M9.A0G) {
                        str = "fb-messenger://interop_one_to_one//%s";
                    } else if (c2m9 == C2M9.A0F) {
                        str = "fb-messenger://interop_group//%s";
                    } else if (ThreadKey.A0a(threadKey)) {
                        str = "fb-messenger://community_channel/%s";
                        string = threadKey.toString();
                    } else {
                        if (c2m9 == C2M9.A0S) {
                            str = "fb-messenger://social_channel/%s";
                        } else if (ThreadKey.A0l(threadKey)) {
                            str = "fb-messenger://broadcast_channel/%s";
                        } else if (ThreadKey.A0j(threadKey)) {
                            str = "fb-messenger://community_subthread/?subthread_fbid=%s";
                        } else {
                            if (!threadKey.A1P()) {
                                C18960nH.A0N("OrcaMessagingIntentUris", "Unsupported threadKey.type %s fallback to thread list", c2m9);
                                strLocaleSafe = "fb-messenger://threads";
                                return AbstractC93734aB.A0H(strLocaleSafe);
                            }
                            str = "fb-messenger://marketplace/%s";
                        }
                        j = threadKey.A04;
                        string = Long.valueOf(j);
                    }
                    j = threadKey.A01;
                    string = Long.valueOf(j);
                }
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, string);
                return AbstractC93734aB.A0H(strLocaleSafe);
            }
            string2 = Long.toString(threadKey.A04);
            str2 = "fb-messenger://groupthreadfbid/%s";
        }
        strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str2, string2);
        return AbstractC93734aB.A0H(strLocaleSafe);
    }

    public Uri A0A(String str) {
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("fb-messenger://user/%s", str);
        LruCache lruCache = C0C4.A00;
        return Uri.parse(strLocaleSafe);
    }
}
