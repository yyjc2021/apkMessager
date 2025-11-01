package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.RJl, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54706RJl implements Serializable {
    public static final long serialVersionUID = 1;
    public JsonDeserializer _deserializer;
    public AbstractC38111ku _idType;
    public C4XP generator;
    public AnonymousClass581 idProperty;
    public C38981mM propertyName;
    public InterfaceC55557RkQ resolver;

    public static C54706RJl A00(C4XP c4xp, InterfaceC55557RkQ interfaceC55557RkQ, AbstractC38111ku abstractC38111ku, JsonDeserializer jsonDeserializer, C38981mM c38981mM, AnonymousClass581 anonymousClass581) {
        C54706RJl c54706RJl = new C54706RJl();
        c54706RJl._idType = abstractC38111ku;
        c54706RJl.propertyName = c38981mM;
        c54706RJl.generator = c4xp;
        c54706RJl.resolver = interfaceC55557RkQ;
        c54706RJl._deserializer = jsonDeserializer;
        c54706RJl.idProperty = anonymousClass581;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54706RJl;
    }
}
