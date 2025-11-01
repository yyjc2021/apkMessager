package p000X;

import java.util.Map;

/* loaded from: classes10.dex */
public final class QZP {
    public static final QLK A01 = new QLK();
    public static final Map A02 = C18N.A10();
    public final Map A00 = C18N.A10();

    public AbstractC53762QaX A00(String str) {
        C24750yX.A0G(str, 0);
        if (str.length() <= 0) {
            throw AnonymousClass001.A0L("navigator name cannot be an empty string");
        }
        AbstractC53762QaX abstractC53762QaX = (AbstractC53762QaX) this.A00.get(str);
        if (abstractC53762QaX != null) {
            return abstractC53762QaX;
        }
        throw C18O.A0X("Could not find Navigator with name \"", str, "\". You must call NavController.addNavigator() for each navigation type.");
    }

    public final void A01(AbstractC53762QaX abstractC53762QaX) {
        String strA00 = A01.A00(abstractC53762QaX.getClass());
        if (strA00.length() <= 0) {
            throw AnonymousClass001.A0L("navigator name cannot be an empty string");
        }
        Map map = this.A00;
        AbstractC53762QaX abstractC53762QaX2 = (AbstractC53762QaX) map.get(strA00);
        if (C24750yX.areEqual(abstractC53762QaX2, abstractC53762QaX)) {
            return;
        }
        boolean z = false;
        if (abstractC53762QaX2 != null && abstractC53762QaX2.A00) {
            z = true;
        }
        if (z) {
            throw C18P.A0d(abstractC53762QaX2, " is replacing an already attached ", AbstractC36438HSt.A0y(abstractC53762QaX, "Navigator "));
        }
        if (abstractC53762QaX.A00) {
            throw AnonymousClass001.A0Q(" is already attached to another NavController", AbstractC36438HSt.A0y(abstractC53762QaX, "Navigator "));
        }
        map.put(strA00, abstractC53762QaX);
    }
}
