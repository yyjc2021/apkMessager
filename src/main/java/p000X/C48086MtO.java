package p000X;

import com.facebook.android.instantexperiences.autofill.model.BrowserExtensionsAutofillData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONException;

/* renamed from: X.MtO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48086MtO {
    public C47168MdY A00;
    public N3V A01;
    public Executor A02;
    public Executor A03;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final ArrayList A00(C48086MtO c48086MtO, String str, List list) throws JSONException {
        ArrayList arrayListA01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        ArrayList arrayListA0t3 = AnonymousClass001.A0t();
        arrayListA0t.addAll(list);
        switch (str.hashCode()) {
            case -1978111884:
                if (str.equals("email-autofill-data")) {
                    arrayListA01 = c48086MtO.A01.A01();
                    arrayListA0t2.addAll(arrayListA01);
                    break;
                }
                break;
            case 1001998627:
                if (str.equals("name-autofill-data")) {
                    arrayListA01 = c48086MtO.A01.A02();
                    arrayListA0t2.addAll(arrayListA01);
                    break;
                }
                break;
            case 1246886620:
                if (str.equals("telephone-autofill-data")) {
                    arrayListA01 = c48086MtO.A01.A03();
                    arrayListA0t2.addAll(arrayListA01);
                    break;
                }
                break;
            case 1540243148:
                if (str.equals("address-autofill-data")) {
                    arrayListA01 = c48086MtO.A01.A00();
                    arrayListA0t2.addAll(arrayListA01);
                    break;
                }
                break;
        }
        ArrayList arrayListA0t4 = AnonymousClass001.A0t();
        arrayListA0t3.addAll(arrayListA0t2);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            BrowserExtensionsAutofillData browserExtensionsAutofillData = (BrowserExtensionsAutofillData) it.next();
            Iterator it2 = arrayListA0t2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (browserExtensionsAutofillData.A06((BrowserExtensionsAutofillData) it2.next())) {
                    arrayListA0t4.add(browserExtensionsAutofillData);
                }
            }
        }
        arrayListA0t.removeAll(arrayListA0t4);
        arrayListA0t3.addAll(arrayListA0t);
        return arrayListA0t3;
    }
}
