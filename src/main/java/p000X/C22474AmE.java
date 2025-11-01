package p000X;

/* renamed from: X.AmE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22474AmE implements InterfaceC30132E9s {

    /* renamed from: $t */
    public final int f939$t;

    public C22474AmE(int i) {
        this.f939$t = i;
    }

    @Override // p000X.InterfaceC30132E9s
    public Class BFS() {
        switch (this.f939$t) {
            case 0:
                return C22567Anm.class;
            case 1:
                return C22566Anl.class;
            case 2:
                return AbstractC26570Cft.class;
            case 3:
                return C4QK.class;
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x005d, code lost:
    
        if (r6 != null) goto L31;
     */
    @Override // p000X.InterfaceC30132E9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object Clm(Object obj, Object obj2) {
        Object obj3;
        Integer num;
        int iIntValue;
        switch (this.f939$t) {
            case 0:
                obj3 = null;
                obj3 = null;
                obj3 = null;
                obj3 = null;
                obj3 = null;
                obj3 = null;
                if (obj == null) {
                    if (!(obj2 instanceof C80043nf)) {
                        if (!obj2.equals(C8nc.A00) && !obj2.equals(C185338nd.A00) && !obj2.equals(C185348ne.A00)) {
                            obj2.equals(C185358nf.A00);
                            return null;
                        }
                    }
                    return new C22567Anm(C22705Aq5.A00, C0RG.A01);
                }
                if (!(obj instanceof C22567Anm)) {
                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(44));
                }
                C22567Anm c22567Anm = (C22567Anm) obj;
                if (!(obj2 instanceof C80043nf)) {
                    if (obj2.equals(C8nc.A00)) {
                        if (c22567Anm == null || (num = c22567Anm.A01) == null || (iIntValue = num.intValue()) == 0) {
                            num = C0RG.A01;
                            break;
                        } else if (iIntValue == 1) {
                            num = C0RG.A00;
                        }
                        AbstractC26049CPs abstractC26049CPs = c22567Anm.A00;
                        C24750yX.A0G(abstractC26049CPs, 1);
                        return new C22567Anm(abstractC26049CPs, num);
                    }
                    if (!obj2.equals(C185338nd.A00)) {
                        if (!obj2.equals(C185348ne.A00)) {
                            if (obj2.equals(C185358nf.A00)) {
                                if ((c22567Anm != null ? c22567Anm.A01 : null) == C0RG.A0C) {
                                    num = C0RG.A01;
                                }
                            }
                            return c22567Anm;
                        }
                        if (c22567Anm != null) {
                            num = C0RG.A0C;
                        }
                        AbstractC26049CPs abstractC26049CPs2 = c22567Anm.A00;
                        C24750yX.A0G(abstractC26049CPs2, 1);
                        return new C22567Anm(abstractC26049CPs2, num);
                    }
                    if (c22567Anm != null) {
                        C22705Aq5 c22705Aq5 = C22705Aq5.A00;
                        Integer num2 = c22567Anm.A01;
                        C24750yX.A0G(num2, 0);
                        C24750yX.A0G(c22705Aq5, 1);
                        return new C22567Anm(c22705Aq5, num2);
                    }
                }
                return new C22567Anm(C22705Aq5.A00, C0RG.A01);
            case 1:
                if (obj == null) {
                    obj3 = null;
                    if (!obj2.equals(C80043nf.A00)) {
                        if (BTR.A00(16, obj2)) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                    }
                    return new C22566Anl(C05A.A0E());
                }
                if (!(obj instanceof C22566Anl)) {
                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(44));
                }
                C22566Anl c22566Anl = (C22566Anl) obj;
                if (!obj2.equals(C80043nf.A00)) {
                    obj3 = c22566Anl;
                    if (BTR.A00(16, obj2)) {
                        if (c22566Anl == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        BTR btr = (BTR) obj2;
                        return new C22566Anl(C05A.A0B(c22566Anl.A00, C18N.A17(btr.A01, btr.A00)));
                    }
                }
                return new C22566Anl(C05A.A0E());
            case 2:
                Object obj4 = obj;
                if (obj == null) {
                    obj4 = null;
                } else if (!(obj instanceof AbstractC26570Cft)) {
                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(44));
                }
                if (obj2 instanceof C80043nf) {
                    return C22701Aq1.A00;
                }
                obj3 = obj4;
                return obj2 instanceof AbstractC26570Cft ? obj2 : obj3;
            case 3:
                Object obj5 = obj;
                if (obj == null) {
                    obj5 = null;
                } else if (!(obj instanceof C4QK)) {
                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(44));
                }
                obj3 = obj5;
                if (BT1.A00(18, obj2)) {
                    BT1 bt1 = (BT1) obj2;
                    return new C4QK(bt1.A01, bt1.A00);
                }
            default:
                return null;
        }
    }
}
