package p000X;

import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.878, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass878 {
    public static final AnonymousClass878 A00 = new AnonymousClass878();

    public static final boolean A00(InterfaceC1519178w interfaceC1519178w) {
        if (interfaceC1519178w == null || !(interfaceC1519178w instanceof C130906Du)) {
            return false;
        }
        C130906Du c130906Du = (C130906Du) interfaceC1519178w;
        return c130906Du.A06.length() > 0 && c130906Du.A00 != null;
    }

    public final LinkedHashMap A01(C113955Wf c113955Wf) {
        boolean z;
        AnonymousClass879 anonymousClass879;
        List list;
        C186318pn c186318pn;
        Object obj;
        List list2;
        C186318pn c186318pn2;
        C24750yX.A0G(c113955Wf, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C69U c69u = C69U.A00;
        C186288pk c186288pk = (C186288pk) c113955Wf.B09(c69u);
        if (c186288pk == null || (list = (List) c186288pk.A00) == null || (c186318pn = (C186318pn) list.get(0)) == null || (obj = c186318pn.A01) == null || !(obj instanceof C139186fT)) {
            z = true;
            linkedHashMap.put(AnonymousClass879.HAS_HEADER, Boolean.valueOf(c113955Wf.A05 != null));
            linkedHashMap.put(AnonymousClass879.HAS_TITLE, Boolean.valueOf(c113955Wf.A0E.length() > 0));
            linkedHashMap.put(AnonymousClass879.HAS_SUBTITLE, Boolean.valueOf(c113955Wf.A0D.length() > 0));
            linkedHashMap.put(AnonymousClass879.HAS_PREVEW_MEDIA, Boolean.valueOf(c113955Wf.A06 != null));
            linkedHashMap.put(AnonymousClass879.HAS_ATTRIBUTION, Boolean.valueOf(c113955Wf.A02 != null));
            linkedHashMap.put(AnonymousClass879.HAS_DEFAULT_CTA, Boolean.valueOf(A00(c113955Wf.A04)));
            anonymousClass879 = AnonymousClass879.HAS_CTA_BUTTON;
            List list3 = c113955Wf.A0G;
            if (list3.isEmpty() || !A00((InterfaceC1519178w) ((C186418px) list3.get(0)).A00)) {
                z = false;
            }
        } else {
            C186288pk c186288pk2 = (C186288pk) c113955Wf.B09(c69u);
            z = false;
            InterfaceC21909AcT interfaceC21909AcT = (c186288pk2 == null || (list2 = (List) c186288pk2.A00) == null || (c186318pn2 = (C186318pn) list2.get(0)) == null) ? null : (InterfaceC21909AcT) c186318pn2.A01;
            C24750yX.A0K(interfaceC21909AcT, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.customtemplate.standardgeneric.StandardGenericXmaCustomTemplateProps");
            C139186fT c139186fT = (C139186fT) interfaceC21909AcT;
            linkedHashMap.put(AnonymousClass879.HAS_HEADER, Boolean.valueOf(c139186fT.A04 != null));
            linkedHashMap.put(AnonymousClass879.HAS_TITLE, Boolean.valueOf(c139186fT.A07.length() > 0));
            linkedHashMap.put(AnonymousClass879.HAS_SUBTITLE, Boolean.valueOf(c139186fT.A06.length() > 0));
            linkedHashMap.put(AnonymousClass879.HAS_PREVEW_MEDIA, Boolean.valueOf(c139186fT.A05 != null));
            linkedHashMap.put(AnonymousClass879.HAS_ATTRIBUTION, Boolean.valueOf(c139186fT.A03 != null));
            linkedHashMap.put(AnonymousClass879.HAS_DEFAULT_CTA, Boolean.valueOf(A00((C130906Du) ((C186318pn) ((List) c186288pk2.A00).get(0)).A00)));
            anonymousClass879 = AnonymousClass879.HAS_CTA_BUTTON;
            List list4 = c139186fT.A08;
            if (!list4.isEmpty() && A00((InterfaceC1519178w) ((C186418px) list4.get(0)).A00)) {
                z = true;
            }
        }
        linkedHashMap.put(anonymousClass879, Boolean.valueOf(z));
        return linkedHashMap;
    }
}
