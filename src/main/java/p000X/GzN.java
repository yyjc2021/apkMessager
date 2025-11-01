package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GzN implements InterfaceC14140d5 {
    public final C4JG A00;
    public final Set A01 = C18N.A13("com.whatsapp");

    @NeverInline
    public GzN(C4JG c4jg) {
        this.A00 = c4jg;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ba  */
    @Override // p000X.InterfaceC14140d5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Boe(Context context, Intent intent, C0QS c0qs) {
        String dataString;
        String strFlattenToString;
        String[] strArr;
        String str;
        Uri data = intent.getData();
        if (data != null) {
            ComponentName component = intent.getComponent();
            if (C24750yX.areEqual(component != null ? component.getPackageName() : null, "com.whatsapp")) {
                String scheme = data.getScheme();
                String host = data.getHost();
                List<String> pathSegments = data.getPathSegments();
                C24750yX.A0C(pathSegments);
                if (C24750yX.areEqual(host, "wa.me") && (C24750yX.areEqual(scheme, "https") || C24750yX.areEqual(scheme, "http"))) {
                    if (pathSegments.size() == 3) {
                        strArr = new String[]{MDo.__redex_internal_original_name, "col", "cat"};
                    } else {
                        if (pathSegments.size() == 2) {
                            strArr = new String[5];
                            strArr[0] = "stickerpack";
                            strArr[1] = "community";
                            strArr[2] = "create";
                            strArr[3] = "help";
                            str = "privacy";
                        } else {
                            if (pathSegments.size() == 1) {
                                String str2 = (String) AbstractC12100Xa.A0a(pathSegments, 0);
                                if (str2 == null || !AbstractC18130li.A0V(str2, "event-link", false)) {
                                    Set setA18 = ECG.A18(new String[]{"code-linking", "aimediainput", "new-list", "status"});
                                    String str3 = (String) AbstractC12100Xa.A0a(pathSegments, 0);
                                    if (AbstractC12100Xa.A15(setA18, str3 != null ? C24750yX.A04(str3) : null)) {
                                    }
                                }
                            } else if (!pathSegments.isEmpty()) {
                                strArr = new String[5];
                                strArr[0] = "pay";
                                strArr[1] = "ph";
                                strArr[2] = "settings";
                                strArr[3] = "archive_settings";
                                str = "support";
                            }
                            String scheme2 = data.getScheme();
                            if (C24750yX.areEqual(scheme2, "whatsapp")) {
                            }
                        }
                        strArr[4] = str;
                    }
                    Set setA182 = ECG.A18(strArr);
                    String str4 = (String) AbstractC12100Xa.A0a(pathSegments, 0);
                    if (!AbstractC12100Xa.A15(setA182, str4 != null ? C24750yX.A04(str4) : null)) {
                    }
                } else {
                    String scheme22 = data.getScheme();
                    dataString = ((!C24750yX.areEqual(scheme22, "whatsapp") || C24750yX.areEqual(scheme22, "whatsapp-consumer")) && AbstractC12100Xa.A15(ECG.A18(new String[]{"pay", "ph", AbstractC165597oP.A00(78), "profile", "product", "stickerpack", "settings", "archive_settings", "directory", "guia", "orders", "status", "channel", "updates", "privacy", "proxy", "help", "event-link", "survey"}), data.getHost())) ? intent.getDataString() : new C0Ha().CtX(data.toString());
                }
            }
            C4JG c4jg = this.A00;
            String packageName = context.getPackageName();
            C24750yX.A0C(packageName);
            ComponentName component2 = intent.getComponent();
            if (component2 == null || (strFlattenToString = component2.flattenToString()) == null) {
                strFlattenToString = "";
            }
            if (dataString != null) {
                C4JG.A00(C4SF.WRITE, c4jg, dataString, strFlattenToString, packageName);
            }
        }
    }

    @Override // p000X.InterfaceC14140d5
    public boolean D8D(Intent intent, C0QS c0qs) {
        C24750yX.A0G(c0qs, 1);
        if (c0qs != C0QS.INTERNAL && c0qs != C0QS.SAME_KEY) {
            Set set = this.A01;
            ComponentName component = intent.getComponent();
            if (AbstractC12100Xa.A15(set, component != null ? component.getPackageName() : null) && intent.getData() != null) {
                return true;
            }
        }
        return false;
    }
}
