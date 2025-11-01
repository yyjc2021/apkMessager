package p000X;

import kotlin.Deprecated;

@Deprecated(message = "this will be removed when old search funnel logging is removed")
/* renamed from: X.Gpf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35297Gpf implements InterfaceC36422HSc {
    public String A00;

    @Override // p000X.C4BU
    public String AxF() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (obj instanceof InterfaceC36422HSc) {
            return C24750yX.areEqual(this.A00, ((C4BU) obj).AxF());
        }
        return false;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
