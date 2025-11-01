package p000X;

/* renamed from: X.9xN */
/* loaded from: classes5.dex */
public final class C209329xN {
    public Integer A00;
    public Integer A01;
    public String A02;

    public C209329xN() {
        Integer num = C0RG.A00;
        this.A00 = num;
        this.A01 = num;
        this.A02 = C18P.A0i();
        A00();
    }

    public final void A00() {
        this.A02 = C18P.A0i();
        Integer num = C0RG.A00;
        this.A00 = num;
        this.A01 = num;
    }

    public final void A01(String str) {
        Integer num;
        C24750yX.A0G(str, 0);
        switch (str.hashCode()) {
            case -1515361731:
                if (str.equals("voice_clip")) {
                    num = C0RG.A04;
                    break;
                } else {
                    return;
                }
            case -1508818661:
                if (str.equals("more_drawer")) {
                    num = C0RG.A0N;
                    break;
                } else {
                    return;
                }
            case -1474995297:
                if (str.equals("appointment")) {
                    num = C0RG.A08;
                    break;
                } else {
                    return;
                }
            case -1207109130:
                if (str.equals("orders;")) {
                    num = C0RG.A07;
                    break;
                } else {
                    return;
                }
            case -557007446:
                if (str.equals("avatar_stickers_ls")) {
                    num = C0RG.A02;
                    break;
                } else {
                    return;
                }
            case -196315310:
                if (str.equals("gallery")) {
                    num = C0RG.A0j;
                    break;
                } else {
                    return;
                }
            case 96850:
                if (str.equals("c4c")) {
                    num = C0RG.A09;
                    break;
                } else {
                    return;
                }
            case 102340:
                if (str.equals("gif")) {
                    num = C0RG.A0C;
                    break;
                } else {
                    return;
                }
            case 96632902:
                if (str.equals("emoji")) {
                    num = C0RG.A0Y;
                    break;
                } else {
                    return;
                }
            case 535918816:
                if (str.equals("roll_call")) {
                    num = C0RG.A0A;
                    break;
                } else {
                    return;
                }
            case 555704345:
                if (str.equals("catalog")) {
                    num = C0RG.A05;
                    break;
                } else {
                    return;
                }
            case 563386781:
                if (str.equals("ephemeral")) {
                    num = C0RG.A03;
                    break;
                } else {
                    return;
                }
            case 1026095412:
                if (str.equals("suggested_expression")) {
                    num = C0RG.A01;
                    break;
                } else {
                    return;
                }
            case 2027793065:
                if (str.equals("saved_reply_v2")) {
                    num = C0RG.A06;
                    break;
                } else {
                    return;
                }
            default:
                return;
        }
        Integer num2 = this.A00;
        if (num2 != num) {
            this.A01 = num2;
            this.A00 = num;
        }
    }
}
