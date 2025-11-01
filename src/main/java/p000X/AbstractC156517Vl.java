package p000X;

/* renamed from: X.7Vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156517Vl {
    public static final void A00(String str, InterfaceC09800Mt interfaceC09800Mt) {
        C24750yX.A0G(interfaceC09800Mt, 1);
        Class cls = ((C08O) interfaceC09800Mt).A00;
        String strA0a = AbstractC10760Rg.A0a("in the polymorphic scope of '", AbstractC069208n.A01(cls), '\'');
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (str == null) {
            sbA0k.append("Class discriminator was missing and no default serializers were registered ");
            sbA0k.append(strA0a);
            sbA0k.append('.');
        } else {
            sbA0k.append("Serializer for subclass '");
            sbA0k.append(str);
            sbA0k.append("' is not found ");
            sbA0k.append(strA0a);
            sbA0k.append(".\nCheck if class with serial name '");
            sbA0k.append(str);
            sbA0k.append("' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '");
            sbA0k.append(str);
            sbA0k.append("' has to be '@Serializable', and the base class '");
            sbA0k.append(AbstractC069208n.A01(cls));
            sbA0k.append("' has to be sealed and '@Serializable'.");
        }
        throw new C79363mS(sbA0k.toString());
    }
}
