package p000X;

import java.util.ArrayList;
import java.util.Map;

/* renamed from: X.5rX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123455rX {
    public final ArrayList A00 = new ArrayList();
    public final ArrayList A02 = new ArrayList();
    public final ArrayList A01 = new ArrayList();

    public static void A00(AbstractC64232va abstractC64232va, AbstractC64232va abstractC64232va2, String str) {
        if (!abstractC64232va.A02.remove(abstractC64232va2)) {
            throw AnonymousClass001.A0T("Tried to remove non-existent input!");
        }
        Map map = abstractC64232va2.A03;
        if (map == null || map.remove(str) == null) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0Z("Tried to remove non-existent input with name: ", str));
        }
    }
}
