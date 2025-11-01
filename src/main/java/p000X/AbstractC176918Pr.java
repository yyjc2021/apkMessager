package p000X;

/* renamed from: X.8Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC176918Pr {
    public static final AbstractC191478zr A00(C80023nd c80023nd) {
        C24750yX.A0G(c80023nd, 0);
        AbstractC191478zr abstractC191478zr = (AbstractC191478zr) c80023nd.A00(AbstractC191478zr.class);
        if (abstractC191478zr != null) {
            return abstractC191478zr;
        }
        if (c80023nd.equals(C80023nd.A02)) {
            return new C191258zO(null);
        }
        throw AnonymousClass001.A0P("ThreadInfoState == null && RpState != CALL_ENDED_RP_STATE");
    }
}
