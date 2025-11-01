package p000X;

/* renamed from: X.6lU */
/* loaded from: classes4.dex */
public final class C142456lU implements InterfaceC30107E8t {
    public final C52052Sj A00;
    public final C52052Sj A01;

    public C142456lU(C41681s6 c41681s6) {
        this.A01 = C1GB.newEventTrigger(c41681s6, "MultipickerGalleryPluginComponentSpec_Key", 1229656774);
        this.A00 = C1GB.newEventTrigger(c41681s6, "MultipickerGalleryPluginComponentSpec_Key", 80407307);
    }

    @Override // p000X.InterfaceC30107E8t
    public boolean BSD() {
        Boolean bool = (Boolean) this.A00.A00(new C7VW(), new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
