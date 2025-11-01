package p000X;

/* renamed from: X.6FO, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6FO implements InterfaceC118405he {
    public final Integer A00;

    public boolean equals(Object obj) {
        return (obj instanceof C6FO) && this.A00 == ((C6FO) obj).A00;
    }

    public int hashCode() {
        int iIntValue = this.A00.intValue();
        return (iIntValue != 0 ? "DEFAULT_HISTORY" : "HISTORY_RECEIVE_WITH_MESSAGE_REPLIED_TO").hashCode() + iIntValue;
    }

    public String toString() {
        return AbstractC93764aE.A0b("EditHistoryItemTypeMetadata(editHistoryType=", this.A00.intValue() != 0 ? "DEFAULT_HISTORY" : "HISTORY_RECEIVE_WITH_MESSAGE_REPLIED_TO");
    }
}
