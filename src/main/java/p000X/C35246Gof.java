package p000X;

import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Gof */
/* loaded from: classes7.dex */
public final class C35246Gof implements EAF {

    /* renamed from: $t */
    public final int f1894$t;
    public final Object A00;

    public C35246Gof(Object obj, int i) {
        this.f1894$t = i;
        this.A00 = obj;
    }

    @Override // p000X.EAF
    public void BuY() {
        switch (this.f1894$t) {
            case 0:
                break;
            case 1:
                C30600EVo.A02((C30600EVo) this.A00);
                break;
            case 2:
                F2j.A05((F2j) this.A00);
                break;
            default:
                F2m.A0G((F2m) this.A00);
                break;
        }
    }

    @Override // p000X.EAF
    public void CGn() {
        switch (this.f1894$t) {
            case 0:
                EW3 ew3 = (EW3) this.A00;
                C34554GbR c34554GbR = ew3.A03;
                if (c34554GbR == null) {
                    C24750yX.A0O("viewModelController");
                    throw C0RU.createAndThrow();
                }
                c34554GbR.A0G = true;
                EW3.A07(ew3, null);
                return;
            case 1:
                C30600EVo c30600EVo = (C30600EVo) this.A00;
                if (c30600EVo.A1X().A0C) {
                    C30600EVo.A05(c30600EVo, false);
                    C30600EVo.A02(c30600EVo);
                    c30600EVo.A1X().A0C = false;
                    C30600EVo.A06(c30600EVo, false);
                    return;
                }
                return;
            case 2:
                F2j.A06((F2j) this.A00);
                return;
            default:
                F2m.A0H((F2m) this.A00);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x00fa  */
    @Override // p000X.EAF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CNd(String str) {
        String str2;
        C34554GbR c34554GbR;
        C34554GbR c34554GbR2;
        switch (this.f1894$t) {
            case 0:
                EW3 ew3 = (EW3) this.A00;
                ew3.A0C = str;
                C34554GbR c34554GbR3 = ew3.A03;
                String str3 = "viewModelController";
                if (c34554GbR3 != null) {
                    String str4 = c34554GbR3.A0C;
                    boolean z = true;
                    if (str4 != null) {
                        boolean z2 = AbstractC18130li.A0Q(str4);
                        if (str != null && !AbstractC18130li.A0Q(str)) {
                            z = false;
                        }
                        if (z) {
                            if (ew3.A03 != null) {
                                LithoView lithoView = ew3.A02;
                                if (lithoView == null) {
                                    str2 = "contentView";
                                    C24750yX.A0O(str2);
                                } else {
                                    ew3.A0F = true;
                                    C41681s6 c41681s6 = lithoView.A0A;
                                    C24750yX.A0C(c41681s6);
                                    lithoView.A10(EW3.A01(c41681s6, ew3, C18N.A0c(), true));
                                    EW3.A02(lithoView, ew3);
                                    if (z2 == z) {
                                    }
                                }
                            }
                            C24750yX.A0O(str3);
                        } else if (z2 == z) {
                            str2 = "searchSurfaceType";
                            if (z2 || !z) {
                                c34554GbR = ew3.A03;
                                if (c34554GbR != null) {
                                    if (c34554GbR.A0G) {
                                        c34554GbR2 = ew3.A03;
                                        if (c34554GbR2 != null) {
                                            if (c34554GbR2.A08 != null) {
                                                String str5 = ew3.A0D;
                                                if (str5 == null) {
                                                    str3 = "sessionId";
                                                } else {
                                                    c34554GbR2.A01(str, str5);
                                                }
                                            }
                                            Integer num = ew3.A09;
                                            if (num != null) {
                                                if ((num != C0RG.A0Y && num != C0RG.A00) || str == null || str.length() < 2) {
                                                    return;
                                                }
                                                C0M4 c0m4 = ew3.A0K.A00;
                                                if (C27743D2e.A00((C27743D2e) c0m4.get()).isMarkerOn(833032290)) {
                                                    C27743D2e.A00((C27743D2e) c0m4.get()).markerEnd(833032290, (short) 4);
                                                }
                                                C27743D2e c27743D2e = (C27743D2e) c0m4.get();
                                                if (ew3.A00 != null) {
                                                    C27743D2e.A00(c27743D2e).markerStart(833032290);
                                                    C27743D2e.A00(c27743D2e).markerAnnotate(833032290, "query", str);
                                                    return;
                                                }
                                                C24750yX.A0O("fbUserSession");
                                            }
                                            C24750yX.A0O(str2);
                                        }
                                    } else {
                                        Integer num2 = ew3.A09;
                                        if (num2 != null) {
                                            if (num2 == C0RG.A00) {
                                                C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(ew3.A0L);
                                                if (ew3.A00 != null) {
                                                    String str6 = str != null ? str : "";
                                                    if (c34441GSb.A05 == null || c34441GSb.A02 == null) {
                                                        C18960nH.A0E("CommunityMessagingSearchSpecificLogger", "searchSessionId or groupId was not initialized!");
                                                    } else {
                                                        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c34441GSb.A07), C18M.A00(2068));
                                                        if (c62112rgA0A.isSampled()) {
                                                            String str7 = c34441GSb.A05;
                                                            if (str7 == null) {
                                                                str3 = "searchSessionId";
                                                            } else {
                                                                c62112rgA0A.A7f("search_session_id", str7);
                                                                C34441GSb.A03(c62112rgA0A, c34441GSb);
                                                                ECJ.A12(c62112rgA0A, "surface", c34441GSb.A00);
                                                                c62112rgA0A.A6X("search_query_length", C18N.A0l(str6.length()));
                                                                c62112rgA0A.A7f("search_query_string", str6);
                                                                c62112rgA0A.Beo();
                                                            }
                                                        }
                                                    }
                                                    c34554GbR2 = ew3.A03;
                                                    if (c34554GbR2 != null) {
                                                    }
                                                }
                                                C24750yX.A0O("fbUserSession");
                                            }
                                        }
                                        C24750yX.A0O(str2);
                                    }
                                }
                                C24750yX.A0O(str3);
                            }
                        } else {
                            GLJ glj = ew3.A06;
                            if (glj == null) {
                                str2 = "impressionItemAccumulator";
                                C24750yX.A0O(str2);
                            } else {
                                glj.A03(false);
                                EW3.A05(ew3);
                                str2 = "searchSurfaceType";
                                if (z2) {
                                    c34554GbR = ew3.A03;
                                    if (c34554GbR != null) {
                                    }
                                    C24750yX.A0O(str3);
                                }
                            }
                        }
                    }
                } else {
                    C24750yX.A0O(str3);
                }
                throw C0RU.createAndThrow();
            case 1:
                C30600EVo.A04((C30600EVo) this.A00, str);
                return;
            case 2:
                F2j.A0D((F2j) this.A00, str);
                return;
            default:
                F2m f2m = (F2m) this.A00;
                F2m.A0O(f2m, str);
                f2m.A1Y().A03(ImmutableList.copyOf((Collection) f2m.A1A), str);
                F2m.A0R(f2m, str);
                return;
        }
    }
}
