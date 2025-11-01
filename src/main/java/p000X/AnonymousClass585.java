package p000X;

import com.fasterxml.jackson.databind.JsonDeserializer;
import java.lang.reflect.Field;

/* renamed from: X.585, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass585 extends AnonymousClass581 {
    public static final long serialVersionUID = 1;
    public final transient Field A00;
    public final C57W _annotated;
    public final boolean _skipNulls;

    public AnonymousClass585(AnonymousClass585 anonymousClass585) {
        super(anonymousClass585);
        C57W c57w = anonymousClass585._annotated;
        this._annotated = c57w;
        Field field = c57w.A00;
        if (field == null) {
            throw AnonymousClass001.A0L("Missing field (broken JDK (de)serialization?)");
        }
        this.A00 = field;
        this._skipNulls = anonymousClass585._skipNulls;
    }

    public Object readResolve() {
        return new AnonymousClass585(this);
    }

    public AnonymousClass585(JsonDeserializer jsonDeserializer, InterfaceC89324Ep interfaceC89324Ep, AnonymousClass585 anonymousClass585) {
        super(jsonDeserializer, interfaceC89324Ep, anonymousClass585);
        this._annotated = anonymousClass585._annotated;
        this.A00 = anonymousClass585.A00;
        this._skipNulls = interfaceC89324Ep == C83723uf.A01;
    }

    public AnonymousClass585(AbstractC38111ku abstractC38111ku, C57W c57w, AbstractC65082x7 abstractC65082x7, AbstractC83623uT abstractC83623uT, C4EZ c4ez) {
        super(abstractC38111ku, abstractC65082x7, abstractC83623uT, c4ez);
        this._annotated = c57w;
        this.A00 = c57w.A00;
        this._skipNulls = this._nullProvider == C83723uf.A01;
    }

    public AnonymousClass585(C38981mM c38981mM, AnonymousClass585 anonymousClass585) {
        super(c38981mM, anonymousClass585);
        this._annotated = anonymousClass585._annotated;
        this.A00 = anonymousClass585.A00;
        this._skipNulls = anonymousClass585._skipNulls;
    }
}
