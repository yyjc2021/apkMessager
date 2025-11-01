package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.common.dextricks.DexStore;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.threadview.model.photo.RefreshableMedia;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.6et, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C138866et implements InterfaceC165047nF {
    public static final C138866et A01 = new C138866et();
    public static final C273418w A00 = C273518x.A00(65574);

    public static final boolean A00(C6DJ c6dj) {
        Integer numBPX = c6dj.BPX();
        return numBPX != null && numBPX.intValue() == 3014;
    }

    @Override // p000X.InterfaceC165047nF
    public int Ae6(C6DJ c6dj) {
        if (A00(c6dj)) {
            return 1;
        }
        Integer numBPX = c6dj.BPX();
        return (numBPX == null || numBPX.intValue() != 3049) ? 0 : 1;
    }

    @Override // p000X.InterfaceC165047nF
    public String Ae7(C6DJ c6dj) {
        Integer numBPX;
        if (A00(c6dj) || ((numBPX = c6dj.BPX()) != null && numBPX.intValue() == 3049)) {
            return ((Resources) A00.A00.get()).getString(2132018156);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String Ah7(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0E;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0E = c139066fHA0E.A0E()) == null || (strA0A = c188558ugA0E.A0A("action_url")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 48) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public Integer Ah8(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0E;
        MJ9 mj9;
        Integer numValueOf;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0E = c139066fHA0E.A0E()) == null || (mj9 = (MJ9) c188558ugA0E.A09("icon_type", MJ9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null || (numValueOf = Integer.valueOf(mj9.ordinal())) == null) ? ((ECS) c6dj).mResultSet.getNullableInteger(0, 46) : numValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String Ah9(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0E;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0E = c139066fHA0E.A0E()) == null || (strA0A = c188558ugA0E.A0A("native_url")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 47) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public Long AhA(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0E;
        String strA0A;
        Long lA0g;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0E = c139066fHA0E.A0E()) == null || (strA0A = c188558ugA0E.A0A("target_id")) == null || (lA0g = AbstractC18180ln.A0g(strA0A)) == null) ? ((ECS) c6dj).mResultSet.getNullableLong(0, 51) : lA0g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhB(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0E;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0E = c139066fHA0E.A0E()) == null || (strA0A = c188558ugA0E.A0A("title")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 44) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhC(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0E;
        EnumC188568uh enumC188568uhA0D;
        String string;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0E = c139066fHA0E.A0E()) == null || (enumC188568uhA0D = c188558ugA0E.A0D()) == null || (string = enumC188568uhA0D.toString()) == null) ? ((ECS) c6dj).mResultSet.getString(0, 45) : C24750yX.A04(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhD(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0F;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0F = c139066fHA0E.A0F()) == null || (strA0A = c188558ugA0F.A0A("action_url")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 58) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public Integer AhE(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0F;
        MJ9 mj9;
        Integer numValueOf;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0F = c139066fHA0E.A0F()) == null || (mj9 = (MJ9) c188558ugA0F.A09("icon_type", MJ9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null || (numValueOf = Integer.valueOf(mj9.ordinal())) == null) ? ((ECS) c6dj).mResultSet.getNullableInteger(0, 56) : numValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhF(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0F;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0F = c139066fHA0E.A0F()) == null || (strA0A = c188558ugA0F.A0A("native_url")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 57) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public Long AhG(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0F;
        String strA0A;
        Long lA0g;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0F = c139066fHA0E.A0F()) == null || (strA0A = c188558ugA0F.A0A("target_id")) == null || (lA0g = AbstractC18180ln.A0g(strA0A)) == null) ? ((ECS) c6dj).mResultSet.getNullableLong(0, 61) : lA0g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhH(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0F;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0F = c139066fHA0E.A0F()) == null || (strA0A = c188558ugA0F.A0A("title")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 54) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhI(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0F;
        EnumC188568uh enumC188568uhA0D;
        String string;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0F = c139066fHA0E.A0F()) == null || (enumC188568uhA0D = c188558ugA0F.A0D()) == null || (string = enumC188568uhA0D.toString()) == null) ? ((ECS) c6dj).mResultSet.getString(0, 55) : C24750yX.A04(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhJ(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0G;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0G = c139066fHA0E.A0G()) == null || (strA0A = c188558ugA0G.A0A("action_url")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 68) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public Integer AhK(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0G;
        MJ9 mj9;
        Integer numValueOf;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0G = c139066fHA0E.A0G()) == null || (mj9 = (MJ9) c188558ugA0G.A09("icon_type", MJ9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null || (numValueOf = Integer.valueOf(mj9.ordinal())) == null) ? ((ECS) c6dj).mResultSet.getNullableInteger(0, 66) : numValueOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhL(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0G;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0G = c139066fHA0E.A0G()) == null || (strA0A = c188558ugA0G.A0A("native_url")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 67) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public Long AhM(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0G;
        String strA0A;
        Long lA0g;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0G = c139066fHA0E.A0G()) == null || (strA0A = c188558ugA0G.A0A("target_id")) == null || (lA0g = AbstractC18180ln.A0g(strA0A)) == null) ? ((ECS) c6dj).mResultSet.getNullableLong(0, 71) : lA0g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhN(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0G;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0G = c139066fHA0E.A0G()) == null || (strA0A = c188558ugA0G.A0A("title")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 64) : strA0A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String AhO(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C188558ug c188558ugA0G;
        EnumC188568uh enumC188568uhA0D;
        String string;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c188558ugA0G = c139066fHA0E.A0G()) == null || (enumC188568uhA0D = c188558ugA0G.A0D()) == null || (string = enumC188568uhA0D.toString()) == null) ? ((ECS) c6dj).mResultSet.getString(0, 65) : C24750yX.A04(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC165047nF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Uri Anx(C6DJ c6dj) {
        Uri uriA0H;
        boolean zOptBoolean;
        AbstractC187648sH abstractC187648sHA02;
        AbstractC187648sH abstractC187648sHA022;
        C139056fG c139056fGAgD;
        Integer numBPX = c6dj.BPX();
        if (numBPX == null || numBPX.intValue() != 3010 || A00(c6dj)) {
            InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
            C139066fH c139066fHA0E = (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null) ? null : c139056fGAgD.A0E();
            if (c139066fHA0E == null || (abstractC187648sHA022 = c139066fHA0E.A02(C139086fJ.class, "attachment_intention")) == null) {
                uriA0H = null;
                if (uriA0H == null) {
                    return uriA0H;
                }
                if (c139066fHA0E == null || (abstractC187648sHA02 = c139066fHA0E.A02(C139086fJ.class, "attachment_intention")) == null) {
                    zOptBoolean = false;
                } else {
                    JSONObject jSONObject = abstractC187648sHA02.A00;
                    zOptBoolean = jSONObject.optBoolean("is_header_image_favicon", jSONObject.optInt("is_header_image_favicon") == 1);
                }
                if (zOptBoolean) {
                    ECS ecs = (ECS) c6dj;
                    String string = ecs.mResultSet.getString(0, 174);
                    if (string == null || string.length() == 0) {
                        return null;
                    }
                    return ((C123075qq) C272118f.A01(68528)).A01(C0RG.A0N, string, null, ecs.mResultSet.getLong(0, 168));
                }
                String string2 = ((ECS) c6dj).mResultSet.getString(0, 81);
                if (string2 != null) {
                    try {
                        return C0C4.A04(string2);
                    } catch (SecurityException | UnsupportedOperationException unused) {
                        return null;
                    }
                }
            } else {
                JSONObject jSONObject2 = abstractC187648sHA022.A00;
                String strOptString = jSONObject2.isNull("favicon_ls_icon") ? null : jSONObject2.optString("favicon_ls_icon");
                if (strOptString != null) {
                    uriA0H = AbstractC93754aD.A0H(strOptString, C6S9.A03);
                }
                if (uriA0H == null) {
                }
            }
        } else {
            C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
            ECS ecs2 = (ECS) c6dj;
            String string3 = ecs2.mResultSet.getString(0, 170);
            C24750yX.A0F(string3);
            if (string3.length() > 0) {
                return c123075qq.A01(C0RG.A01, string3, null, ecs2.mResultSet.getLong(0, 168));
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    @Override // p000X.InterfaceC165047nF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Uri ArE(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        AbstractC187648sH abstractC187648sHA02;
        Integer numBPX = c6dj.BPX();
        if (numBPX == null || numBPX.intValue() != 2005) {
            InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
            if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (abstractC187648sHA02 = c139066fHA0E.A02(C139086fJ.class, "attachment_intention")) == null) {
                C123075qq c123075qq = (C123075qq) C272118f.A01(68528);
                ECS ecs = (ECS) c6dj;
                String string = ecs.mResultSet.getString(0, 174);
                if (string != null && string.length() != 0) {
                    return c123075qq.A01(C0RG.A0N, string, null, ecs.mResultSet.getLong(0, 168));
                }
            } else {
                JSONObject jSONObject = abstractC187648sHA02.A00;
                if (!jSONObject.optBoolean("is_header_image_favicon", jSONObject.optInt("is_header_image_favicon") == 1)) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public C6SD ArG(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        AbstractC187648sH abstractC187648sHA02;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        if (interfaceC114275YqBPU != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E = c139056fGAgD.A0E()) != null && (abstractC187648sHA02 = c139066fHA0E.A02(C139096fK.class, DexStore.CONFIG_FILENAME)) != null && new C139806gV(abstractC187648sHA02.A00).A0C("header_as_overlay")) {
            return C6SD.A05;
        }
        Integer nullableInteger = ((ECS) c6dj).mResultSet.getNullableInteger(0, 219);
        if (nullableInteger == null) {
            return C6SD.A04;
        }
        C6SD c6sd = (C6SD) C6SD.A00.get(nullableInteger);
        return c6sd == null ? C6SD.A06 : c6sd;
    }

    @Override // p000X.InterfaceC165047nF
    public Integer AyJ(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C7AH c7ahA0D;
        C7AJ c7ajA0D;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c7ahA0D = c139066fHA0E.A0D()) == null || (c7ajA0D = c7ahA0D.A0D()) == null) {
            return null;
        }
        return Integer.valueOf(c7ajA0D.A00.optInt("media_attachment_count"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    @Override // p000X.InterfaceC165047nF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Uri Ayj(C6DJ c6dj) {
        Integer nullableInteger;
        boolean z = false;
        Integer numBPX = c6dj.BPX();
        if (numBPX != null && numBPX.intValue() == 2000 && (nullableInteger = ((ECS) c6dj).mResultSet.getNullableInteger(0, 178)) != null && nullableInteger.intValue() == 1) {
            z = true;
        }
        if (z || A00(c6dj)) {
            Integer numBPX2 = c6dj.BPX();
            if (numBPX2 != null && numBPX2.intValue() == 3010 && !A00(c6dj)) {
                return null;
            }
            ECS ecs = (ECS) c6dj;
            String string = ecs.mResultSet.getString(0, 170);
            C24750yX.A0F(string);
            if (string.length() > 0) {
                return ((C123075qq) C272118f.A01(68528)).A01(C0RG.A01, string, null, ecs.mResultSet.getLong(0, 168));
            }
        } else {
            ECS ecs2 = (ECS) c6dj;
            String string2 = ecs2.mResultSet.getString(0, 29);
            if (string2 != null && string2.startsWith("image/")) {
                C066307b c066307b = new C066307b(0, 1);
                Integer nullableInteger2 = ecs2.mResultSet.getNullableInteger(0, 33);
                if (nullableInteger2 != null && c066307b.A00(nullableInteger2.intValue())) {
                    C066307b c066307b2 = new C066307b(0, 1);
                    Integer nullableInteger3 = ecs2.mResultSet.getNullableInteger(0, 34);
                    if (nullableInteger3 == null || !c066307b2.A00(nullableInteger3.intValue())) {
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String Azq(C6DJ c6dj) {
        return ((ECS) c6dj).mResultSet.getString(0, 164);
    }

    @Override // p000X.InterfaceC165047nF
    public int B3w(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        int iOrdinal = C6S9.A02((interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null) ? null : c139056fGAgD.A0E()).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return 1;
            }
            if (iOrdinal == 3) {
                return 2;
            }
            if (iOrdinal == 4) {
                return 3;
            }
            if (iOrdinal == 2) {
                return 4;
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String B5y(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C7AH c7ahA0D;
        AbstractC187648sH abstractC187648sHA02;
        C7A7 c7a7A0D;
        String strA0A;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        return (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c7ahA0D = c139066fHA0E.A0D()) == null || (abstractC187648sHA02 = c7ahA0D.A02(C153537Fs.class, "playable")) == null || (c7a7A0D = new C7AJ(abstractC187648sHA02.A00).A0D()) == null || (strA0A = c7a7A0D.A0A("url")) == null) ? ((ECS) c6dj).mResultSet.getString(0, 18) : strA0A;
    }

    @Override // p000X.InterfaceC165047nF
    public String B79(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C7AH c7ahA0D;
        C7AJ c7ajA0D;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c7ahA0D = c139066fHA0E.A0D()) == null || (c7ajA0D = c7ahA0D.A0D()) == null) {
            return null;
        }
        return c7ajA0D.A0A("preview_url_list");
    }

    @Override // p000X.InterfaceC165047nF
    public RefreshableMedia B9B(C6DJ c6dj) {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC165047nF
    public String BK8(C6DJ c6dj) {
        return ((ECS) c6dj).mResultSet.getString(0, 77);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    @Override // p000X.InterfaceC165047nF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BTI BPS(C6DJ c6dj) {
        AbstractC187648sH abstractC187648sHA02;
        C153767Gp c153767Gp;
        C153477Fm c153477FmA0D;
        ImmutableList immutableListA06;
        boolean zA0C;
        Integer num;
        String str;
        Object objBPU = c6dj.BPU();
        if (objBPU != null && (abstractC187648sHA02 = ((AbstractC187648sH) objBPU).A02(C139146fP.class, "extension")) != null && AbstractC93754aD.A01(abstractC187648sHA02) == -1742676370 && (c153477FmA0D = (c153767Gp = new C153767Gp(abstractC187648sHA02.A00)).A0D()) != null && (immutableListA06 = c153477FmA0D.A06("avatar_views", C153467Fl.class)) != null) {
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA06);
            Iterator<E> it = immutableListA06.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectA11 = AbstractC93744aC.A11(it);
                String strA0A = new C153497Fo(jSONObjectA11).A0A("id");
                UserKey userKeyA0a = strA0A != null ? C18N.A0a(strA0A) : null;
                String strA0A2 = new C153497Fo(jSONObjectA11).A0A("size");
                Integer[] numArrA00 = C0RG.A00(3);
                int length = numArrA00.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        num = numArrA00[i];
                        switch (num.intValue()) {
                            case 1:
                                str = "MEDIUM";
                                break;
                            case 2:
                                str = "LARGE";
                                break;
                            default:
                                str = "SMALL";
                                break;
                        }
                        if (!str.equals(strA0A2)) {
                            i++;
                        }
                    } else {
                        num = C0RG.A01;
                    }
                }
                AbstractC187648sH abstractC187648sHA022 = new C153497Fo(jSONObjectA11).A02(C153487Fn.class, "image");
                arrayListA1R.add(new BTH(userKeyA0a, num, abstractC187648sHA022 != null ? new C7A7(abstractC187648sHA022.A00).A0A("url") : null, new C153497Fo(jSONObjectA11).A0A("view_decor_type"), new C153497Fo(jSONObjectA11).A0A("view_footer_title")));
            }
            if (!arrayListA1R.isEmpty()) {
                C153477Fm c153477FmA0D2 = c153767Gp.A0D();
                Integer numA00 = c153477FmA0D2 != null ? AbstractC157637aM.A00(c153477FmA0D2.A0B("avatar_view_space")) : C0RG.A00;
                C153477Fm c153477FmA0D3 = c153767Gp.A0D();
                String strA0A3 = c153477FmA0D3 != null ? c153477FmA0D3.A0A("avatar_view_alignment") : null;
                C153477Fm c153477FmA0D4 = c153767Gp.A0D();
                if (c153477FmA0D4 != null) {
                    zA0C = c153477FmA0D4.A0C("show_viewer_last");
                    if (Boolean.valueOf(zA0C) == null) {
                        zA0C = false;
                    }
                }
                return new BTI(new BTD(numA00, strA0A3, arrayListA1R, zA0C));
            }
        }
        C9HV c9hvA00 = AbstractC138886ev.A00(c6dj);
        if (c9hvA00 != null) {
            return new BTI(0, null, c9hvA00);
        }
        return null;
    }

    @Override // p000X.InterfaceC165047nF
    public Integer BPV(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        AbstractC187648sH abstractC187648sHA02;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (abstractC187648sHA02 = c139066fHA0E.A02(C139096fK.class, DexStore.CONFIG_FILENAME)) == null || !new C139806gV(abstractC187648sHA02.A00).A0C("body_as_overlay")) {
            return C6SC.A00.A01(interfaceC114275YqBPU, c6dj);
        }
        return 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.net.Uri] */
    @Override // p000X.InterfaceC165047nF
    public C186328po CwL(C6DJ c6dj) {
        Integer num;
        C139066fH c139066fHA0E;
        C7AH c7ahA0D;
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E2;
        C7AH c7ahA0D2;
        EnumC112775Qf enumC112775Qf;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        if (interfaceC114275YqBPU == null) {
            String strAjB = c6dj.AjB();
            boolean zA04 = 0;
            if (strAjB != null) {
                try {
                    zA04 = C0C4.A04(strAjB);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (zA04 != 0) {
                    zA04 = AbstractC12100Xa.A15(AbstractC141906kR.A00, zA04.getHost());
                    if (zA04 != 0) {
                        String strA00 = AbstractC22351AkC.A00(121);
                        num = C0RG.A00;
                        return new C186328po(strA00, num);
                    }
                }
            }
            return null;
        }
        C139056fG c139056fGAgD2 = interfaceC114275YqBPU.AgD();
        if (c139056fGAgD2 != null && (c139066fHA0E = c139056fGAgD2.A0E()) != null && (c7ahA0D = c139066fHA0E.A0D()) != null && (strA00 = c7ahA0D.A0A("source_text")) != null && (c139056fGAgD = interfaceC114275YqBPU.AgD()) != null && (c139066fHA0E2 = c139056fGAgD.A0E()) != null && (c7ahA0D2 = c139066fHA0E2.A0D()) != null && (enumC112775Qf = (EnumC112775Qf) c7ahA0D2.A09("subtitle_decoration_type", EnumC112775Qf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) != null) {
            switch (enumC112775Qf.ordinal()) {
                case 2:
                    num = C0RG.A00;
                    break;
                case 3:
                    num = C0RG.A01;
                    break;
                case 5:
                    num = C0RG.A0C;
                    break;
                case 6:
                    num = C0RG.A0N;
                    break;
                case 7:
                    num = C0RG.A0Y;
                    break;
                case 8:
                    num = C0RG.A0u;
                    break;
                case 9:
                    num = C0RG.A15;
                    break;
            }
            return new C186328po(strA00, num);
        }
        return null;
    }

    @Override // p000X.InterfaceC165047nF
    public Boolean D7v(C6DJ c6dj) {
        C139056fG c139056fGAgD;
        C139066fH c139066fHA0E;
        C7AH c7ahA0D;
        C7AJ c7ajA0D;
        InterfaceC114275Yq interfaceC114275YqBPU = c6dj.BPU();
        if (interfaceC114275YqBPU == null || (c139056fGAgD = interfaceC114275YqBPU.AgD()) == null || (c139066fHA0E = c139056fGAgD.A0E()) == null || (c7ahA0D = c139066fHA0E.A0D()) == null || (c7ajA0D = c7ahA0D.A0D()) == null) {
            return null;
        }
        return Boolean.valueOf(c7ajA0D.A0C("should_hide_play_button"));
    }
}
