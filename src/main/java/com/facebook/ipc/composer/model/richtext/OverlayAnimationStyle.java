package com.facebook.ipc.composer.model.richtext;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C54143QqF;
import p000X.ECF;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC39391nP;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class OverlayAnimationStyle implements Parcelable {
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(53);
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public double A04;
    public double A05;
    public double A06;
    public double A07;
    public double A08;
    public double A09;
    public double A0A;
    public double A0B;
    public double A0C;
    public double A0D;
    public double A0E;
    public double A0F;
    public double A0G;
    public double A0H;
    public double A0I;
    public double A0J;
    public double A0K;
    public ImmutableList A0L;
    public ImmutableList A0M;
    public String A0N;
    public String A0O;
    public String A0P;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:106:0x004b A[Catch: Exception -> 0x0241, TryCatch #0 {Exception -> 0x0241, blocks: (B:102:0x0034, B:104:0x003e, B:105:0x0048, B:106:0x004b, B:110:0x0058, B:112:0x0060, B:113:0x0065, B:115:0x006d, B:116:0x0072, B:118:0x007a, B:119:0x007f, B:121:0x0087, B:122:0x008c, B:124:0x0094, B:125:0x0099, B:127:0x00a1, B:128:0x00a8, B:130:0x00b0, B:131:0x00b7, B:133:0x00bf, B:134:0x00c4, B:136:0x00cc, B:137:0x00d2, B:139:0x00da, B:185:0x01bc, B:140:0x00e4, B:142:0x00ec, B:143:0x00f2, B:145:0x00fa, B:146:0x0100, B:148:0x0108, B:149:0x010e, B:151:0x0117, B:152:0x011d, B:154:0x0126, B:155:0x012c, B:157:0x0135, B:158:0x013b, B:160:0x0144, B:161:0x014a, B:163:0x0152, B:164:0x0158, B:166:0x0160, B:167:0x0166, B:169:0x016e, B:170:0x0174, B:172:0x017c, B:173:0x0182, B:175:0x018a, B:176:0x0190, B:178:0x0198, B:179:0x019e, B:181:0x01a6, B:182:0x01ac, B:184:0x01b4, B:186:0x01c1, B:188:0x01c9, B:107:0x004e), top: B:194:0x0034 }] */
        /* JADX WARN: Type inference failed for: r13v1, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v2, types: [X.3k5] */
        /* JADX WARN: Type inference failed for: r13v3, types: [X.1nP] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            ?? r13;
            EnumC39391nP enumC39391nPA00;
            String str;
            String str2;
            double dA12 = 0.0d;
            double dA122 = 0.0d;
            double dA123 = 0.0d;
            ImmutableList immutableListA01 = null;
            double dA124 = 0.0d;
            double dA125 = 0.0d;
            double dA126 = 0.0d;
            double dA127 = 0.0d;
            double dA128 = 0.0d;
            double dA129 = 0.0d;
            double dA1210 = 0.0d;
            double dA1211 = 0.0d;
            double dA1212 = 0.0d;
            double dA1213 = 0.0d;
            double dA1214 = 0.0d;
            double dA1215 = 0.0d;
            double dA1216 = 0.0d;
            double dA1217 = 0.0d;
            ImmutableList immutableListA012 = null;
            double dA1218 = 0.0d;
            double dA1219 = 0.0d;
            double dA1220 = 0.0d;
            double dA1221 = 0.0d;
            String strA0z = "";
            String strA04 = "";
            String strA042 = "";
            do {
                try {
                    r13 = abstractC78133k5;
                    if (r13.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(r13);
                        switch (strA0q.hashCode()) {
                            case -2034131477:
                                if (!strA0q.equals("rotation_speed_max")) {
                                    r13.A2B();
                                    break;
                                } else {
                                    dA1214 = r13.A12();
                                    break;
                                }
                            case -2034131239:
                                if (strA0q.equals("rotation_speed_min")) {
                                    dA1215 = r13.A12();
                                    break;
                                }
                                break;
                            case -1877595921:
                                if (strA0q.equals("scale_max")) {
                                    dA1216 = r13.A12();
                                    break;
                                }
                                break;
                            case -1877595683:
                                if (strA0q.equals("scale_min")) {
                                    dA1217 = r13.A12();
                                    break;
                                }
                                break;
                            case -1737478607:
                                if (strA0q.equals("particle_base_width")) {
                                    dA125 = r13.A12();
                                    break;
                                }
                                break;
                            case -1473727072:
                                if (strA0q.equals("scaling_lifetime_values")) {
                                    immutableListA012 = AbstractC39481nm.A01(r13, c4mv, Double.class);
                                    break;
                                }
                                break;
                            case -1436329390:
                                if (strA0q.equals("fading_lifetime_values")) {
                                    immutableListA01 = AbstractC39481nm.A01(r13, c4mv, Double.class);
                                    break;
                                }
                                break;
                            case -1074007945:
                                if (strA0q.equals("rotation_angle_max")) {
                                    dA1212 = r13.A12();
                                    break;
                                }
                                break;
                            case -1074007707:
                                if (strA0q.equals("rotation_angle_min")) {
                                    dA1213 = r13.A12();
                                    break;
                                }
                                break;
                            case -877823864:
                                if (strA0q.equals("image_uri")) {
                                    strA04 = AbstractC39481nm.A04(r13);
                                    str = "imageUri";
                                    str2 = strA04;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                r13.A2B();
                                break;
                            case -429698455:
                                if (strA0q.equals("delay_m_s_until_next_event")) {
                                    dA123 = r13.A12();
                                    break;
                                }
                                break;
                            case -140990954:
                                if (strA0q.equals("particle_count")) {
                                    dA126 = r13.A12();
                                    break;
                                }
                                break;
                            case 3355:
                                if (strA0q.equals("id")) {
                                    strA0z = ECH.A0z(r13, "id");
                                    break;
                                }
                                break;
                            case 138321723:
                                if (strA0q.equals("velocity_x_max")) {
                                    dA1218 = r13.A12();
                                    break;
                                }
                                break;
                            case 138321961:
                                if (strA0q.equals("velocity_x_min")) {
                                    dA1219 = r13.A12();
                                    break;
                                }
                                break;
                            case 139245244:
                                if (strA0q.equals("velocity_y_max")) {
                                    dA1220 = r13.A12();
                                    break;
                                }
                                break;
                            case 139245482:
                                if (strA0q.equals("velocity_y_min")) {
                                    dA1221 = r13.A12();
                                    break;
                                }
                                break;
                            case 645916965:
                                if (strA0q.equals("acceleration_max")) {
                                    dA12 = r13.A12();
                                    break;
                                }
                                break;
                            case 645917203:
                                if (strA0q.equals("acceleration_min")) {
                                    dA122 = r13.A12();
                                    break;
                                }
                                break;
                            case 1127968361:
                                if (strA0q.equals("particle_initial_x_max")) {
                                    dA127 = r13.A12();
                                    break;
                                }
                                break;
                            case 1127968599:
                                if (strA0q.equals("particle_initial_x_min")) {
                                    dA128 = r13.A12();
                                    break;
                                }
                                break;
                            case 1128891882:
                                if (strA0q.equals("particle_initial_y_max")) {
                                    dA129 = r13.A12();
                                    break;
                                }
                                break;
                            case 1128892120:
                                if (strA0q.equals("particle_initial_y_min")) {
                                    dA1210 = r13.A12();
                                    break;
                                }
                                break;
                            case 1539743260:
                                if (strA0q.equals("particle_base_height")) {
                                    dA124 = r13.A12();
                                    break;
                                }
                                break;
                            case 1597530974:
                                if (strA0q.equals("repeat_type")) {
                                    strA042 = AbstractC39481nm.A04(r13);
                                    str = "repeatType";
                                    str2 = strA042;
                                    C2N6.A07(str2, str);
                                    break;
                                }
                                r13.A2B();
                                break;
                            case 1899114692:
                                if (strA0q.equals("particle_lifetime_m_s")) {
                                    dA1211 = r13.A12();
                                    break;
                                }
                                break;
                        }
                    }
                    enumC39391nPA00 = AbstractC39461ni.A00(r13);
                    r13 = EnumC39391nP.A02;
                } catch (Exception e) {
                    AbstractC53796QbS.A01(r13, OverlayAnimationStyle.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (enumC39391nPA00 != r13);
            OverlayAnimationStyle overlayAnimationStyle = new OverlayAnimationStyle();
            overlayAnimationStyle.A00 = dA12;
            overlayAnimationStyle.A01 = dA122;
            overlayAnimationStyle.A02 = dA123;
            overlayAnimationStyle.A0L = immutableListA01;
            ECF.A1W(strA0z);
            overlayAnimationStyle.A0N = strA0z;
            String str3 = strA04;
            C2N6.A07(str3, "imageUri");
            overlayAnimationStyle.A0O = str3;
            overlayAnimationStyle.A03 = dA124;
            overlayAnimationStyle.A04 = dA125;
            overlayAnimationStyle.A05 = dA126;
            overlayAnimationStyle.A06 = dA127;
            overlayAnimationStyle.A07 = dA128;
            overlayAnimationStyle.A08 = dA129;
            overlayAnimationStyle.A09 = dA1210;
            overlayAnimationStyle.A0A = dA1211;
            String str4 = strA042;
            C2N6.A07(str4, "repeatType");
            overlayAnimationStyle.A0P = str4;
            overlayAnimationStyle.A0B = dA1212;
            overlayAnimationStyle.A0C = dA1213;
            overlayAnimationStyle.A0D = dA1214;
            overlayAnimationStyle.A0E = dA1215;
            overlayAnimationStyle.A0F = dA1216;
            overlayAnimationStyle.A0G = dA1217;
            overlayAnimationStyle.A0M = immutableListA012;
            overlayAnimationStyle.A0H = dA1218;
            overlayAnimationStyle.A0I = dA1219;
            overlayAnimationStyle.A0J = dA1220;
            overlayAnimationStyle.A0K = dA1221;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return overlayAnimationStyle;
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            OverlayAnimationStyle overlayAnimationStyle = (OverlayAnimationStyle) obj;
            c4mk.A0m();
            double d = overlayAnimationStyle.A00;
            c4mk.A16("acceleration_max");
            c4mk.A0o(d);
            double d2 = overlayAnimationStyle.A01;
            c4mk.A16("acceleration_min");
            c4mk.A0o(d2);
            double d3 = overlayAnimationStyle.A02;
            c4mk.A16("delay_m_s_until_next_event");
            c4mk.A0o(d3);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "fading_lifetime_values", overlayAnimationStyle.A0L);
            AbstractC39481nm.A0E(c4mk, "id", overlayAnimationStyle.A0N);
            AbstractC39481nm.A0E(c4mk, "image_uri", overlayAnimationStyle.A0O);
            double d4 = overlayAnimationStyle.A03;
            c4mk.A16("particle_base_height");
            c4mk.A0o(d4);
            double d5 = overlayAnimationStyle.A04;
            c4mk.A16("particle_base_width");
            c4mk.A0o(d5);
            double d6 = overlayAnimationStyle.A05;
            c4mk.A16("particle_count");
            c4mk.A0o(d6);
            double d7 = overlayAnimationStyle.A06;
            c4mk.A16("particle_initial_x_max");
            c4mk.A0o(d7);
            double d8 = overlayAnimationStyle.A07;
            c4mk.A16("particle_initial_x_min");
            c4mk.A0o(d8);
            double d9 = overlayAnimationStyle.A08;
            c4mk.A16("particle_initial_y_max");
            c4mk.A0o(d9);
            double d10 = overlayAnimationStyle.A09;
            c4mk.A16("particle_initial_y_min");
            c4mk.A0o(d10);
            double d11 = overlayAnimationStyle.A0A;
            c4mk.A16("particle_lifetime_m_s");
            c4mk.A0o(d11);
            AbstractC39481nm.A0E(c4mk, "repeat_type", overlayAnimationStyle.A0P);
            double d12 = overlayAnimationStyle.A0B;
            c4mk.A16("rotation_angle_max");
            c4mk.A0o(d12);
            double d13 = overlayAnimationStyle.A0C;
            c4mk.A16("rotation_angle_min");
            c4mk.A0o(d13);
            double d14 = overlayAnimationStyle.A0D;
            c4mk.A16("rotation_speed_max");
            c4mk.A0o(d14);
            double d15 = overlayAnimationStyle.A0E;
            c4mk.A16("rotation_speed_min");
            c4mk.A0o(d15);
            double d16 = overlayAnimationStyle.A0F;
            c4mk.A16("scale_max");
            c4mk.A0o(d16);
            double d17 = overlayAnimationStyle.A0G;
            c4mk.A16("scale_min");
            c4mk.A0o(d17);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "scaling_lifetime_values", overlayAnimationStyle.A0M);
            double d18 = overlayAnimationStyle.A0H;
            c4mk.A16("velocity_x_max");
            c4mk.A0o(d18);
            double d19 = overlayAnimationStyle.A0I;
            c4mk.A16("velocity_x_min");
            c4mk.A0o(d19);
            double d20 = overlayAnimationStyle.A0J;
            c4mk.A16("velocity_y_max");
            c4mk.A0o(d20);
            double d21 = overlayAnimationStyle.A0K;
            c4mk.A16("velocity_y_min");
            c4mk.A0o(d21);
            c4mk.A0j();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof OverlayAnimationStyle) {
                OverlayAnimationStyle overlayAnimationStyle = (OverlayAnimationStyle) obj;
                if (this.A00 != overlayAnimationStyle.A00 || this.A01 != overlayAnimationStyle.A01 || this.A02 != overlayAnimationStyle.A02 || !C24750yX.areEqual(this.A0L, overlayAnimationStyle.A0L) || !C24750yX.areEqual(this.A0N, overlayAnimationStyle.A0N) || !C24750yX.areEqual(this.A0O, overlayAnimationStyle.A0O) || this.A03 != overlayAnimationStyle.A03 || this.A04 != overlayAnimationStyle.A04 || this.A05 != overlayAnimationStyle.A05 || this.A06 != overlayAnimationStyle.A06 || this.A07 != overlayAnimationStyle.A07 || this.A08 != overlayAnimationStyle.A08 || this.A09 != overlayAnimationStyle.A09 || this.A0A != overlayAnimationStyle.A0A || !C24750yX.areEqual(this.A0P, overlayAnimationStyle.A0P) || this.A0B != overlayAnimationStyle.A0B || this.A0C != overlayAnimationStyle.A0C || this.A0D != overlayAnimationStyle.A0D || this.A0E != overlayAnimationStyle.A0E || this.A0F != overlayAnimationStyle.A0F || this.A0G != overlayAnimationStyle.A0G || !C24750yX.areEqual(this.A0M, overlayAnimationStyle.A0M) || this.A0H != overlayAnimationStyle.A0H || this.A0I != overlayAnimationStyle.A0I || this.A0J != overlayAnimationStyle.A0J || this.A0K != overlayAnimationStyle.A0K) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A00(this.A0K, C2N6.A00(this.A0J, C2N6.A00(this.A0I, C2N6.A00(this.A0H, C2N6.A04(this.A0M, C2N6.A00(this.A0G, C2N6.A00(this.A0F, C2N6.A00(this.A0E, C2N6.A00(this.A0D, C2N6.A00(this.A0C, C2N6.A00(this.A0B, C2N6.A04(this.A0P, C2N6.A00(this.A0A, C2N6.A00(this.A09, C2N6.A00(this.A08, C2N6.A00(this.A07, C2N6.A00(this.A06, C2N6.A00(this.A05, C2N6.A00(this.A04, C2N6.A00(this.A03, C2N6.A04(this.A0O, C2N6.A04(this.A0N, C2N6.A04(this.A0L, C2N6.A00(this.A02, C2N6.A00(this.A01, C18O.A00(Double.doubleToLongBits(this.A00)) + 31)))))))))))))))))))))))));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(this.A00);
        parcel.writeDouble(this.A01);
        parcel.writeDouble(this.A02);
        ImmutableList immutableList = this.A0L;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                AbstractC50866Og1.A17(parcel, c4ggA16);
            }
        }
        parcel.writeString(this.A0N);
        parcel.writeString(this.A0O);
        parcel.writeDouble(this.A03);
        parcel.writeDouble(this.A04);
        parcel.writeDouble(this.A05);
        parcel.writeDouble(this.A06);
        parcel.writeDouble(this.A07);
        parcel.writeDouble(this.A08);
        parcel.writeDouble(this.A09);
        parcel.writeDouble(this.A0A);
        parcel.writeString(this.A0P);
        parcel.writeDouble(this.A0B);
        parcel.writeDouble(this.A0C);
        parcel.writeDouble(this.A0D);
        parcel.writeDouble(this.A0E);
        parcel.writeDouble(this.A0F);
        parcel.writeDouble(this.A0G);
        ImmutableList immutableList2 = this.A0M;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                AbstractC50866Og1.A17(parcel, c4ggA162);
            }
        }
        parcel.writeDouble(this.A0H);
        parcel.writeDouble(this.A0I);
        parcel.writeDouble(this.A0J);
        parcel.writeDouble(this.A0K);
    }
}
