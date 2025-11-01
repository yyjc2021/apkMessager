package p000X;

/* renamed from: X.EEq */
/* loaded from: classes7.dex */
public final class C30243EEq implements InterfaceC36382HQh {

    /* renamed from: $t */
    public final int f1635$t;

    public C30243EEq(int i) {
        this.f1635$t = i;
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKn(G3Q g3q) {
        switch (this.f1635$t) {
            case 2:
                return g3q;
            case 3:
            case 5:
                return AnonymousClass001.A0K();
            case 4:
                return C18N.A0g();
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKt(C30246EEu c30246EEu) {
        switch (this.f1635$t) {
            case 0:
                return c30246EEu.A08;
            case 1:
                return c30246EEu;
            case 2:
                return null;
            case 3:
            case 4:
            case 5:
                return C18N.A0g();
            case 6:
                C24750yX.A0G(c30246EEu, 0);
                return c30246EEu.A08(F3L.A00);
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL3(Integer num) {
        switch (this.f1635$t) {
            case 3:
            case 5:
                return C18N.A0g();
            case 4:
                return Boolean.valueOf(C18O.A1W(num, C0RG.A00));
            case 6:
                C24750yX.A0G(num, 0);
                switch (num.intValue()) {
                    case 1:
                        return "GLOBAL_SEARCH_ENTRYPOINT";
                    case 2:
                        return "SEE_ALL_RESULTS";
                    case 3:
                        return "LOADING_SPINNER";
                    case 4:
                        return "EB_RESTORE_PIN_LINK";
                    case 5:
                        return "CHAT_HISTORY_PROGRESS_LINK";
                    default:
                        return "MESSAGE_SEARCH_ENTRYPOINT";
                }
            default:
                return null;
        }
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL5() {
        switch (this.f1635$t) {
            case 3:
            case 4:
            case 5:
                return C18N.A0g();
            default:
                return null;
        }
    }
}
