package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.5nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC121425nk {
    public static final C121585o0 A00() {
        return new C121585o0(AbstractC16250gj.A1H(new C121435nl(), new C121445nm(), new C121455nn(), new C121465no(), new C121475np(), new C121485nq(), new C121495nr(), new C121505ns(), new InterfaceC163827l7() { // from class: X.5nt
            public final C121525nu A00 = new C121525nu();

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC163827l7
            public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
                C119245jk c119245jk;
                EnumC119175jM enumC119175jM;
                C124895uK c124895uK;
                C24750yX.A0G(c119195jf, 0);
                C24750yX.A0G(c121415nj, 1);
                C0K4 c0k4 = c119195jf.A02;
                C119235jj c119235jj = (C119235jj) c0k4.getValue();
                if (c119235jj != null && (c119245jk = (C119245jk) c119235jj.A01.getValue()) != null && (enumC119175jM = c119245jk.A00.type.sdkType) != null && enumC119175jM != EnumC119175jM.A05) {
                    C119235jj c119235jj2 = (C119235jj) c0k4.getValue();
                    if (c119235jj2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C119245jk c119245jk2 = (C119245jk) c119235jj2.A01.getValue();
                    if (c119245jk2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    try {
                        c124895uK = C121525nu.A00(c121415nj, this.A00, c119195jf, c119245jk2);
                    } catch (C155207Mt | IllegalArgumentException | NullPointerException unused) {
                        c124895uK = new C124895uK(c119245jk2, null, false);
                    }
                    if (!c124895uK.A02) {
                        final ImmutableList immutableList = c124895uK.A01;
                        InterfaceC162767jK interfaceC162767jK = new InterfaceC162767jK(immutableList) { // from class: X.5uL
                            public final ImmutableList A00;

                            {
                                this.A00 = immutableList;
                            }

                            @Override // p000X.InterfaceC162767jK
                            public ImmutableMap ACb() {
                                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                                ImmutableList immutableList2 = this.A00;
                                if (immutableList2 != null && !immutableList2.isEmpty()) {
                                    StringBuilder sb = new StringBuilder();
                                    C4GG it = immutableList2.iterator();
                                    C24750yX.A0C(it);
                                    while (it.hasNext()) {
                                        C119255jl c119255jl = (C119255jl) it.next();
                                        if (sb.length() > 0) {
                                            AnonymousClass001.A1G(sb);
                                        }
                                        sb.append(c119255jl.A00.type.name());
                                    }
                                    builder.put("filterNames", sb.toString());
                                }
                                ImmutableMap immutableMapBuild = builder.build();
                                C24750yX.A0C(immutableMapBuild);
                                return immutableMapBuild;
                            }
                        };
                        if (immutableList == null || immutableList.isEmpty()) {
                            C119245jk c119245jk3 = c124895uK.A00;
                            return c119245jk3 != null ? new C124745u3(interfaceC162767jK, null, null, c119245jk3, "Failed filter clause", null, false, false, false) : AbstractC124735u2.A02(interfaceC162767jK, "failed_context_filter");
                        }
                        C119255jl c119255jl = (C119255jl) immutableList.get(0);
                        if (c119255jl == null) {
                            C24750yX.A0F(c119255jl);
                        }
                        C24750yX.A0G(c119255jl, 1);
                        return new C124745u3(interfaceC162767jK, null, c119255jl, null, "Failed context filter", null, false, false, false);
                    }
                }
                return AbstractC124735u2.A00();
            }

            @Override // p000X.InterfaceC163827l7
            public String DLX() {
                return "client_filters";
            }
        }, new C121545nw(), new C121555nx(), new C121565ny(), new C121575nz()));
    }
}
