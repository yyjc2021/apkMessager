package p000X;

/* renamed from: X.Mx1 */
/* loaded from: classes9.dex */
public final class C48236Mx1 {
    public final C48357Mzv A00() {
        if (NDW.A06 == null) {
            throw AnonymousClass001.A0P("W3CAppClient is not initialized yet");
        }
        NDW ndw = NDW.A06;
        if (ndw != null) {
            return (C48357Mzv) ndw.A01.getValue();
        }
        C24750yX.A0O("managerInstance");
        throw C0RU.createAndThrow();
    }
}
