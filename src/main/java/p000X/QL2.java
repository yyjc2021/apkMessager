package p000X;

import androidx.media3.common.util.CodecSpecificDataUtil;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QL2 {
    public float A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public C52661Pr9 A0C;
    public String A0D;
    public List A0E;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1037:0x06e4 A[Catch: ArrayIndexOutOfBoundsException -> 0x09bb, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x09bb, blocks: (B:666:0x0007, B:669:0x0021, B:671:0x002a, B:672:0x003a, B:673:0x003d, B:676:0x006a, B:679:0x007c, B:682:0x00a6, B:687:0x00e9, B:688:0x00f5, B:701:0x0131, B:706:0x015d, B:708:0x0163, B:709:0x016c, B:710:0x0171, B:711:0x0174, B:713:0x017a, B:715:0x0185, B:716:0x0188, B:718:0x018f, B:720:0x0194, B:738:0x01cc, B:740:0x01d2, B:742:0x01d8, B:748:0x01e8, B:752:0x01f0, B:754:0x01f8, B:755:0x01fe, B:756:0x0204, B:757:0x0207, B:746:0x01e2, B:745:0x01df, B:758:0x020a, B:723:0x019b, B:726:0x01a7, B:728:0x01ad, B:729:0x01b2, B:731:0x01b9, B:732:0x01bd, B:759:0x020d, B:761:0x0213, B:763:0x0217, B:764:0x021c, B:765:0x0230, B:767:0x0238, B:768:0x023a, B:771:0x0240, B:773:0x0245, B:774:0x0248, B:776:0x024c, B:777:0x0257, B:783:0x0263, B:784:0x026f, B:785:0x0272, B:786:0x0274, B:789:0x0290, B:794:0x029f, B:797:0x02c7, B:796:0x02b0, B:790:0x0298, B:798:0x02ca, B:801:0x02d1, B:802:0x02d8, B:805:0x02de, B:806:0x02e6, B:807:0x02e8, B:815:0x02fb, B:811:0x02f2, B:813:0x02f6, B:814:0x02f8, B:818:0x0308, B:821:0x0311, B:822:0x0316, B:824:0x0320, B:826:0x0325, B:827:0x0330, B:829:0x0337, B:831:0x0341, B:832:0x0343, B:834:0x0357, B:839:0x036e, B:845:0x0382, B:849:0x03ae, B:850:0x03bd, B:854:0x03c4, B:858:0x03cb, B:860:0x03d1, B:862:0x03d7, B:863:0x03da, B:864:0x03dd, B:865:0x03e0, B:866:0x03e3, B:870:0x03ee, B:871:0x03f6, B:874:0x0401, B:876:0x0407, B:877:0x0409, B:880:0x040f, B:884:0x0420, B:890:0x0437, B:892:0x043b, B:893:0x0452, B:894:0x0459, B:897:0x0460, B:899:0x0464, B:901:0x0468, B:903:0x046e, B:904:0x0473, B:905:0x0476, B:906:0x0479, B:908:0x048f, B:911:0x0499, B:912:0x04ad, B:914:0x04bb, B:917:0x04d8, B:919:0x04e0, B:930:0x0512, B:922:0x04f0, B:923:0x04f3, B:925:0x04f7, B:927:0x0504, B:928:0x0509, B:929:0x050c, B:931:0x0515, B:936:0x0531, B:938:0x0535, B:940:0x0544, B:941:0x054a, B:943:0x054f, B:945:0x0555, B:948:0x055d, B:950:0x0561, B:952:0x0569, B:955:0x0571, B:957:0x0575, B:961:0x057d, B:963:0x0594, B:964:0x05a6, B:966:0x05bb, B:970:0x05c6, B:967:0x05bf, B:976:0x05d1, B:977:0x05da, B:978:0x05df, B:979:0x05e2, B:981:0x05e6, B:983:0x05ec, B:984:0x05ef, B:987:0x05f6, B:989:0x0608, B:991:0x0618, B:993:0x0620, B:994:0x0623, B:995:0x062c, B:997:0x0632, B:1003:0x064f, B:1006:0x0658, B:1007:0x065d, B:1009:0x0679, B:1011:0x067f, B:1013:0x0688, B:1017:0x069f, B:1019:0x06ba, B:1021:0x06c0, B:1022:0x06c3, B:1025:0x06c9, B:1026:0x06ce, B:1030:0x06d6, B:1035:0x06e0, B:1037:0x06e4, B:1039:0x06ea, B:1040:0x06ed, B:1041:0x06f0, B:1042:0x06f6, B:1043:0x06f9, B:1044:0x06fc, B:1046:0x0709, B:1047:0x070c, B:1058:0x0728, B:1059:0x0730, B:1061:0x0736, B:1063:0x073a, B:1064:0x073f, B:1066:0x0745, B:1069:0x074e, B:1090:0x0789, B:1092:0x0790, B:1093:0x0796, B:1096:0x07a2, B:1098:0x07af, B:1102:0x07da, B:1165:0x0920, B:1166:0x0934, B:1167:0x0959, B:1076:0x0761, B:1079:0x0767, B:1082:0x076f, B:1085:0x0777, B:1087:0x077e, B:1088:0x0783, B:1089:0x0786, B:1068:0x074b, B:1052:0x0717, B:1054:0x071d, B:1055:0x0720, B:1056:0x0723, B:1016:0x0694, B:885:0x042b, B:842:0x037b, B:1104:0x07e6, B:1168:0x095e, B:1108:0x0804, B:1110:0x0838, B:1114:0x085c, B:1115:0x0860, B:1120:0x086b, B:1121:0x0874, B:1123:0x087c, B:1126:0x0888, B:1127:0x088f, B:1129:0x0897, B:1130:0x089e, B:1132:0x08a1, B:1138:0x08b2, B:1140:0x08bc, B:1141:0x08c0, B:1144:0x08cb, B:1146:0x08db, B:1148:0x08df, B:1149:0x08e2, B:1151:0x08eb, B:1153:0x08f1, B:1155:0x08f5, B:1156:0x08f8, B:1157:0x08ff, B:1159:0x0905, B:1160:0x090a, B:1162:0x090f, B:1137:0x08ac, B:1169:0x096b, B:1171:0x0971, B:1173:0x097a, B:1172:0x0976), top: B:1183:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x07e6 A[Catch: ArrayIndexOutOfBoundsException -> 0x09bb, EDGE_INSN: B:1240:0x07e6->B:1104:0x07e6 BREAK  A[LOOP:24: B:837:0x036a->B:842:0x037b], TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x09bb, blocks: (B:666:0x0007, B:669:0x0021, B:671:0x002a, B:672:0x003a, B:673:0x003d, B:676:0x006a, B:679:0x007c, B:682:0x00a6, B:687:0x00e9, B:688:0x00f5, B:701:0x0131, B:706:0x015d, B:708:0x0163, B:709:0x016c, B:710:0x0171, B:711:0x0174, B:713:0x017a, B:715:0x0185, B:716:0x0188, B:718:0x018f, B:720:0x0194, B:738:0x01cc, B:740:0x01d2, B:742:0x01d8, B:748:0x01e8, B:752:0x01f0, B:754:0x01f8, B:755:0x01fe, B:756:0x0204, B:757:0x0207, B:746:0x01e2, B:745:0x01df, B:758:0x020a, B:723:0x019b, B:726:0x01a7, B:728:0x01ad, B:729:0x01b2, B:731:0x01b9, B:732:0x01bd, B:759:0x020d, B:761:0x0213, B:763:0x0217, B:764:0x021c, B:765:0x0230, B:767:0x0238, B:768:0x023a, B:771:0x0240, B:773:0x0245, B:774:0x0248, B:776:0x024c, B:777:0x0257, B:783:0x0263, B:784:0x026f, B:785:0x0272, B:786:0x0274, B:789:0x0290, B:794:0x029f, B:797:0x02c7, B:796:0x02b0, B:790:0x0298, B:798:0x02ca, B:801:0x02d1, B:802:0x02d8, B:805:0x02de, B:806:0x02e6, B:807:0x02e8, B:815:0x02fb, B:811:0x02f2, B:813:0x02f6, B:814:0x02f8, B:818:0x0308, B:821:0x0311, B:822:0x0316, B:824:0x0320, B:826:0x0325, B:827:0x0330, B:829:0x0337, B:831:0x0341, B:832:0x0343, B:834:0x0357, B:839:0x036e, B:845:0x0382, B:849:0x03ae, B:850:0x03bd, B:854:0x03c4, B:858:0x03cb, B:860:0x03d1, B:862:0x03d7, B:863:0x03da, B:864:0x03dd, B:865:0x03e0, B:866:0x03e3, B:870:0x03ee, B:871:0x03f6, B:874:0x0401, B:876:0x0407, B:877:0x0409, B:880:0x040f, B:884:0x0420, B:890:0x0437, B:892:0x043b, B:893:0x0452, B:894:0x0459, B:897:0x0460, B:899:0x0464, B:901:0x0468, B:903:0x046e, B:904:0x0473, B:905:0x0476, B:906:0x0479, B:908:0x048f, B:911:0x0499, B:912:0x04ad, B:914:0x04bb, B:917:0x04d8, B:919:0x04e0, B:930:0x0512, B:922:0x04f0, B:923:0x04f3, B:925:0x04f7, B:927:0x0504, B:928:0x0509, B:929:0x050c, B:931:0x0515, B:936:0x0531, B:938:0x0535, B:940:0x0544, B:941:0x054a, B:943:0x054f, B:945:0x0555, B:948:0x055d, B:950:0x0561, B:952:0x0569, B:955:0x0571, B:957:0x0575, B:961:0x057d, B:963:0x0594, B:964:0x05a6, B:966:0x05bb, B:970:0x05c6, B:967:0x05bf, B:976:0x05d1, B:977:0x05da, B:978:0x05df, B:979:0x05e2, B:981:0x05e6, B:983:0x05ec, B:984:0x05ef, B:987:0x05f6, B:989:0x0608, B:991:0x0618, B:993:0x0620, B:994:0x0623, B:995:0x062c, B:997:0x0632, B:1003:0x064f, B:1006:0x0658, B:1007:0x065d, B:1009:0x0679, B:1011:0x067f, B:1013:0x0688, B:1017:0x069f, B:1019:0x06ba, B:1021:0x06c0, B:1022:0x06c3, B:1025:0x06c9, B:1026:0x06ce, B:1030:0x06d6, B:1035:0x06e0, B:1037:0x06e4, B:1039:0x06ea, B:1040:0x06ed, B:1041:0x06f0, B:1042:0x06f6, B:1043:0x06f9, B:1044:0x06fc, B:1046:0x0709, B:1047:0x070c, B:1058:0x0728, B:1059:0x0730, B:1061:0x0736, B:1063:0x073a, B:1064:0x073f, B:1066:0x0745, B:1069:0x074e, B:1090:0x0789, B:1092:0x0790, B:1093:0x0796, B:1096:0x07a2, B:1098:0x07af, B:1102:0x07da, B:1165:0x0920, B:1166:0x0934, B:1167:0x0959, B:1076:0x0761, B:1079:0x0767, B:1082:0x076f, B:1085:0x0777, B:1087:0x077e, B:1088:0x0783, B:1089:0x0786, B:1068:0x074b, B:1052:0x0717, B:1054:0x071d, B:1055:0x0720, B:1056:0x0723, B:1016:0x0694, B:885:0x042b, B:842:0x037b, B:1104:0x07e6, B:1168:0x095e, B:1108:0x0804, B:1110:0x0838, B:1114:0x085c, B:1115:0x0860, B:1120:0x086b, B:1121:0x0874, B:1123:0x087c, B:1126:0x0888, B:1127:0x088f, B:1129:0x0897, B:1130:0x089e, B:1132:0x08a1, B:1138:0x08b2, B:1140:0x08bc, B:1141:0x08c0, B:1144:0x08cb, B:1146:0x08db, B:1148:0x08df, B:1149:0x08e2, B:1151:0x08eb, B:1153:0x08f1, B:1155:0x08f5, B:1156:0x08f8, B:1157:0x08ff, B:1159:0x0905, B:1160:0x090a, B:1162:0x090f, B:1137:0x08ac, B:1169:0x096b, B:1171:0x0971, B:1173:0x097a, B:1172:0x0976), top: B:1183:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:1104:0x07e6 A[Catch: ArrayIndexOutOfBoundsException -> 0x09bb, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x09bb, blocks: (B:666:0x0007, B:669:0x0021, B:671:0x002a, B:672:0x003a, B:673:0x003d, B:676:0x006a, B:679:0x007c, B:682:0x00a6, B:687:0x00e9, B:688:0x00f5, B:701:0x0131, B:706:0x015d, B:708:0x0163, B:709:0x016c, B:710:0x0171, B:711:0x0174, B:713:0x017a, B:715:0x0185, B:716:0x0188, B:718:0x018f, B:720:0x0194, B:738:0x01cc, B:740:0x01d2, B:742:0x01d8, B:748:0x01e8, B:752:0x01f0, B:754:0x01f8, B:755:0x01fe, B:756:0x0204, B:757:0x0207, B:746:0x01e2, B:745:0x01df, B:758:0x020a, B:723:0x019b, B:726:0x01a7, B:728:0x01ad, B:729:0x01b2, B:731:0x01b9, B:732:0x01bd, B:759:0x020d, B:761:0x0213, B:763:0x0217, B:764:0x021c, B:765:0x0230, B:767:0x0238, B:768:0x023a, B:771:0x0240, B:773:0x0245, B:774:0x0248, B:776:0x024c, B:777:0x0257, B:783:0x0263, B:784:0x026f, B:785:0x0272, B:786:0x0274, B:789:0x0290, B:794:0x029f, B:797:0x02c7, B:796:0x02b0, B:790:0x0298, B:798:0x02ca, B:801:0x02d1, B:802:0x02d8, B:805:0x02de, B:806:0x02e6, B:807:0x02e8, B:815:0x02fb, B:811:0x02f2, B:813:0x02f6, B:814:0x02f8, B:818:0x0308, B:821:0x0311, B:822:0x0316, B:824:0x0320, B:826:0x0325, B:827:0x0330, B:829:0x0337, B:831:0x0341, B:832:0x0343, B:834:0x0357, B:839:0x036e, B:845:0x0382, B:849:0x03ae, B:850:0x03bd, B:854:0x03c4, B:858:0x03cb, B:860:0x03d1, B:862:0x03d7, B:863:0x03da, B:864:0x03dd, B:865:0x03e0, B:866:0x03e3, B:870:0x03ee, B:871:0x03f6, B:874:0x0401, B:876:0x0407, B:877:0x0409, B:880:0x040f, B:884:0x0420, B:890:0x0437, B:892:0x043b, B:893:0x0452, B:894:0x0459, B:897:0x0460, B:899:0x0464, B:901:0x0468, B:903:0x046e, B:904:0x0473, B:905:0x0476, B:906:0x0479, B:908:0x048f, B:911:0x0499, B:912:0x04ad, B:914:0x04bb, B:917:0x04d8, B:919:0x04e0, B:930:0x0512, B:922:0x04f0, B:923:0x04f3, B:925:0x04f7, B:927:0x0504, B:928:0x0509, B:929:0x050c, B:931:0x0515, B:936:0x0531, B:938:0x0535, B:940:0x0544, B:941:0x054a, B:943:0x054f, B:945:0x0555, B:948:0x055d, B:950:0x0561, B:952:0x0569, B:955:0x0571, B:957:0x0575, B:961:0x057d, B:963:0x0594, B:964:0x05a6, B:966:0x05bb, B:970:0x05c6, B:967:0x05bf, B:976:0x05d1, B:977:0x05da, B:978:0x05df, B:979:0x05e2, B:981:0x05e6, B:983:0x05ec, B:984:0x05ef, B:987:0x05f6, B:989:0x0608, B:991:0x0618, B:993:0x0620, B:994:0x0623, B:995:0x062c, B:997:0x0632, B:1003:0x064f, B:1006:0x0658, B:1007:0x065d, B:1009:0x0679, B:1011:0x067f, B:1013:0x0688, B:1017:0x069f, B:1019:0x06ba, B:1021:0x06c0, B:1022:0x06c3, B:1025:0x06c9, B:1026:0x06ce, B:1030:0x06d6, B:1035:0x06e0, B:1037:0x06e4, B:1039:0x06ea, B:1040:0x06ed, B:1041:0x06f0, B:1042:0x06f6, B:1043:0x06f9, B:1044:0x06fc, B:1046:0x0709, B:1047:0x070c, B:1058:0x0728, B:1059:0x0730, B:1061:0x0736, B:1063:0x073a, B:1064:0x073f, B:1066:0x0745, B:1069:0x074e, B:1090:0x0789, B:1092:0x0790, B:1093:0x0796, B:1096:0x07a2, B:1098:0x07af, B:1102:0x07da, B:1165:0x0920, B:1166:0x0934, B:1167:0x0959, B:1076:0x0761, B:1079:0x0767, B:1082:0x076f, B:1085:0x0777, B:1087:0x077e, B:1088:0x0783, B:1089:0x0786, B:1068:0x074b, B:1052:0x0717, B:1054:0x071d, B:1055:0x0720, B:1056:0x0723, B:1016:0x0694, B:885:0x042b, B:842:0x037b, B:1104:0x07e6, B:1168:0x095e, B:1108:0x0804, B:1110:0x0838, B:1114:0x085c, B:1115:0x0860, B:1120:0x086b, B:1121:0x0874, B:1123:0x087c, B:1126:0x0888, B:1127:0x088f, B:1129:0x0897, B:1130:0x089e, B:1132:0x08a1, B:1138:0x08b2, B:1140:0x08bc, B:1141:0x08c0, B:1144:0x08cb, B:1146:0x08db, B:1148:0x08df, B:1149:0x08e2, B:1151:0x08eb, B:1153:0x08f1, B:1155:0x08f5, B:1156:0x08f8, B:1157:0x08ff, B:1159:0x0905, B:1160:0x090a, B:1162:0x090f, B:1137:0x08ac, B:1169:0x096b, B:1171:0x0971, B:1173:0x097a, B:1172:0x0976), top: B:1183:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:692:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:696:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:738:0x01cc A[Catch: ArrayIndexOutOfBoundsException -> 0x09bb, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x09bb, blocks: (B:666:0x0007, B:669:0x0021, B:671:0x002a, B:672:0x003a, B:673:0x003d, B:676:0x006a, B:679:0x007c, B:682:0x00a6, B:687:0x00e9, B:688:0x00f5, B:701:0x0131, B:706:0x015d, B:708:0x0163, B:709:0x016c, B:710:0x0171, B:711:0x0174, B:713:0x017a, B:715:0x0185, B:716:0x0188, B:718:0x018f, B:720:0x0194, B:738:0x01cc, B:740:0x01d2, B:742:0x01d8, B:748:0x01e8, B:752:0x01f0, B:754:0x01f8, B:755:0x01fe, B:756:0x0204, B:757:0x0207, B:746:0x01e2, B:745:0x01df, B:758:0x020a, B:723:0x019b, B:726:0x01a7, B:728:0x01ad, B:729:0x01b2, B:731:0x01b9, B:732:0x01bd, B:759:0x020d, B:761:0x0213, B:763:0x0217, B:764:0x021c, B:765:0x0230, B:767:0x0238, B:768:0x023a, B:771:0x0240, B:773:0x0245, B:774:0x0248, B:776:0x024c, B:777:0x0257, B:783:0x0263, B:784:0x026f, B:785:0x0272, B:786:0x0274, B:789:0x0290, B:794:0x029f, B:797:0x02c7, B:796:0x02b0, B:790:0x0298, B:798:0x02ca, B:801:0x02d1, B:802:0x02d8, B:805:0x02de, B:806:0x02e6, B:807:0x02e8, B:815:0x02fb, B:811:0x02f2, B:813:0x02f6, B:814:0x02f8, B:818:0x0308, B:821:0x0311, B:822:0x0316, B:824:0x0320, B:826:0x0325, B:827:0x0330, B:829:0x0337, B:831:0x0341, B:832:0x0343, B:834:0x0357, B:839:0x036e, B:845:0x0382, B:849:0x03ae, B:850:0x03bd, B:854:0x03c4, B:858:0x03cb, B:860:0x03d1, B:862:0x03d7, B:863:0x03da, B:864:0x03dd, B:865:0x03e0, B:866:0x03e3, B:870:0x03ee, B:871:0x03f6, B:874:0x0401, B:876:0x0407, B:877:0x0409, B:880:0x040f, B:884:0x0420, B:890:0x0437, B:892:0x043b, B:893:0x0452, B:894:0x0459, B:897:0x0460, B:899:0x0464, B:901:0x0468, B:903:0x046e, B:904:0x0473, B:905:0x0476, B:906:0x0479, B:908:0x048f, B:911:0x0499, B:912:0x04ad, B:914:0x04bb, B:917:0x04d8, B:919:0x04e0, B:930:0x0512, B:922:0x04f0, B:923:0x04f3, B:925:0x04f7, B:927:0x0504, B:928:0x0509, B:929:0x050c, B:931:0x0515, B:936:0x0531, B:938:0x0535, B:940:0x0544, B:941:0x054a, B:943:0x054f, B:945:0x0555, B:948:0x055d, B:950:0x0561, B:952:0x0569, B:955:0x0571, B:957:0x0575, B:961:0x057d, B:963:0x0594, B:964:0x05a6, B:966:0x05bb, B:970:0x05c6, B:967:0x05bf, B:976:0x05d1, B:977:0x05da, B:978:0x05df, B:979:0x05e2, B:981:0x05e6, B:983:0x05ec, B:984:0x05ef, B:987:0x05f6, B:989:0x0608, B:991:0x0618, B:993:0x0620, B:994:0x0623, B:995:0x062c, B:997:0x0632, B:1003:0x064f, B:1006:0x0658, B:1007:0x065d, B:1009:0x0679, B:1011:0x067f, B:1013:0x0688, B:1017:0x069f, B:1019:0x06ba, B:1021:0x06c0, B:1022:0x06c3, B:1025:0x06c9, B:1026:0x06ce, B:1030:0x06d6, B:1035:0x06e0, B:1037:0x06e4, B:1039:0x06ea, B:1040:0x06ed, B:1041:0x06f0, B:1042:0x06f6, B:1043:0x06f9, B:1044:0x06fc, B:1046:0x0709, B:1047:0x070c, B:1058:0x0728, B:1059:0x0730, B:1061:0x0736, B:1063:0x073a, B:1064:0x073f, B:1066:0x0745, B:1069:0x074e, B:1090:0x0789, B:1092:0x0790, B:1093:0x0796, B:1096:0x07a2, B:1098:0x07af, B:1102:0x07da, B:1165:0x0920, B:1166:0x0934, B:1167:0x0959, B:1076:0x0761, B:1079:0x0767, B:1082:0x076f, B:1085:0x0777, B:1087:0x077e, B:1088:0x0783, B:1089:0x0786, B:1068:0x074b, B:1052:0x0717, B:1054:0x071d, B:1055:0x0720, B:1056:0x0723, B:1016:0x0694, B:885:0x042b, B:842:0x037b, B:1104:0x07e6, B:1168:0x095e, B:1108:0x0804, B:1110:0x0838, B:1114:0x085c, B:1115:0x0860, B:1120:0x086b, B:1121:0x0874, B:1123:0x087c, B:1126:0x0888, B:1127:0x088f, B:1129:0x0897, B:1130:0x089e, B:1132:0x08a1, B:1138:0x08b2, B:1140:0x08bc, B:1141:0x08c0, B:1144:0x08cb, B:1146:0x08db, B:1148:0x08df, B:1149:0x08e2, B:1151:0x08eb, B:1153:0x08f1, B:1155:0x08f5, B:1156:0x08f8, B:1157:0x08ff, B:1159:0x0905, B:1160:0x090a, B:1162:0x090f, B:1137:0x08ac, B:1169:0x096b, B:1171:0x0971, B:1173:0x097a, B:1172:0x0976), top: B:1183:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:750:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static QL2 A00(C6OJ c6oj, C52661Pr9 c52661Pr9, boolean z) {
        C52492PoJ c52492PoJ;
        int i;
        int iA03;
        int iA032;
        int iA033;
        boolean zA06;
        int i2;
        int i3;
        int i4;
        int iA00;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        C52661Pr9 c52661Pr92 = c52661Pr9;
        try {
            int iA0B = AbstractC50863Ofy.A0B(c6oj, z ? 4 : 21) & 3;
            int iA0B2 = c6oj.A0B();
            int i7 = c6oj.A01;
            int i8 = 0;
            for (int i9 = 0; i9 < iA0B2; i9++) {
                int iA0A = AbstractC50863Ofy.A0A(c6oj, 1);
                for (int i10 = 0; i10 < iA0A; i10++) {
                    int iA0G = c6oj.A0G();
                    i8 += iA0G + 4;
                    c6oj.A0Y(iA0G);
                }
            }
            c6oj.A0X(i7);
            byte[] bArr = new byte[i8];
            String strA02 = null;
            int i11 = 0;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            int i17 = -1;
            int i18 = -1;
            int i19 = -1;
            int i20 = -1;
            float f = 1.0f;
            int i21 = -1;
            for (int i22 = 0; i22 < iA0B2; i22++) {
                int iA0B3 = c6oj.A0B() & 63;
                int iA0G2 = c6oj.A0G();
                for (int i23 = 0; i23 < iA0G2; i23++) {
                    int iA0G3 = c6oj.A0G();
                    System.arraycopy(AbstractC54069Qnd.A01, 0, bArr, i11, 4);
                    int i24 = i11 + 4;
                    System.arraycopy(c6oj.A02, c6oj.A01, bArr, i24, iA0G3);
                    if (iA0B3 == 32) {
                        if (i23 == 0) {
                            C53998QlG c53998QlG = new C53998QlG(bArr, i24, i24 + iA0G3);
                            C52559PpS c52559PpSA03 = AbstractC54069Qnd.A03(c53998QlG);
                            c53998QlG.A05(4);
                            boolean zA062 = c53998QlG.A06();
                            boolean zA063 = c53998QlG.A06();
                            int iA034 = c53998QlG.A03(6) + 1;
                            int iA035 = c53998QlG.A03(3);
                            c53998QlG.A05(17);
                            C52672PrQ c52672PrQA04 = AbstractC54069Qnd.A04(null, c53998QlG, iA035, true);
                            int i25 = iA035;
                            if (c53998QlG.A06()) {
                                i25 = 0;
                            }
                            while (i25 <= iA035) {
                                C53998QlG.A00(c53998QlG);
                                C53998QlG.A00(c53998QlG);
                                C53998QlG.A00(c53998QlG);
                                i25++;
                            }
                            int iA036 = c53998QlG.A03(6);
                            int iA002 = C53998QlG.A00(c53998QlG) + 1;
                            ImmutableList immutableListM411of = ImmutableList.m411of((Object) c52672PrQA04);
                            C52490PoH c52490PoH = new C52490PoH();
                            c52490PoH.A00 = ImmutableList.copyOf((Collection) immutableListM411of);
                            c52490PoH.A01 = new int[1];
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (iA034 >= 2) {
                                boolean z4 = iA002 >= 2;
                                if (zA062) {
                                    boolean z5 = zA063;
                                    int i26 = iA036 + 1;
                                    boolean zA1U = C18O.A1U(i26, iA034);
                                    if (z4 && z5 && zA1U) {
                                        Class cls = Integer.TYPE;
                                        int[][] iArr = (int[][]) Array.newInstance((Class<?>) cls, iA002, i26);
                                        int[] iArr2 = new int[iA002];
                                        int[] iArr3 = new int[iA002];
                                        iArr[0][0] = 0;
                                        iArr2[0] = 1;
                                        iArr3[0] = 0;
                                        for (int i27 = 1; i27 < iA002; i27++) {
                                            int i28 = 0;
                                            for (int i29 = 0; i29 <= iA036; i29++) {
                                                if (c53998QlG.A06()) {
                                                    iArr[i27][i28] = i29;
                                                    iArr3[i27] = i29;
                                                    i28++;
                                                }
                                                iArr2[i27] = i28;
                                            }
                                        }
                                        if (c53998QlG.A06()) {
                                            c53998QlG.A05(64);
                                            if (c53998QlG.A06()) {
                                                C53998QlG.A00(c53998QlG);
                                            }
                                            int iA003 = C53998QlG.A00(c53998QlG);
                                            for (int i30 = 0; i30 < iA003; i30++) {
                                                C53998QlG.A00(c53998QlG);
                                                if (i30 == 0 || c53998QlG.A06()) {
                                                    boolean zA064 = c53998QlG.A06();
                                                    boolean zA065 = c53998QlG.A06();
                                                    z3 = zA065;
                                                    z2 = zA064;
                                                    if (zA064 || zA065) {
                                                        zA06 = c53998QlG.A06();
                                                        if (zA06) {
                                                            c53998QlG.A05(19);
                                                        }
                                                        c53998QlG.A05(8);
                                                        if (zA06) {
                                                            c53998QlG.A05(4);
                                                        }
                                                        c53998QlG.A05(15);
                                                        i3 = zA065;
                                                        i2 = zA064;
                                                    }
                                                    for (i4 = 0; i4 <= iA035; i4++) {
                                                        if (c53998QlG.A06() || c53998QlG.A06()) {
                                                            C53998QlG.A00(c53998QlG);
                                                        } else {
                                                            if (c53998QlG.A06()) {
                                                                iA00 = 0;
                                                            }
                                                            i5 = i2 + i3;
                                                            for (i6 = 0; i6 < i5; i6++) {
                                                                for (int i31 = 0; i31 <= iA00; i31++) {
                                                                    C53998QlG.A00(c53998QlG);
                                                                    C53998QlG.A00(c53998QlG);
                                                                    if (zA06) {
                                                                        C53998QlG.A00(c53998QlG);
                                                                        C53998QlG.A00(c53998QlG);
                                                                    }
                                                                    c53998QlG.A04();
                                                                }
                                                            }
                                                        }
                                                        iA00 = C53998QlG.A00(c53998QlG);
                                                        i5 = i2 + i3;
                                                        while (i6 < i5) {
                                                        }
                                                    }
                                                } else {
                                                    z2 = false;
                                                    z3 = false;
                                                }
                                                zA06 = false;
                                                i3 = z3;
                                                i2 = z2;
                                                while (i4 <= iA035) {
                                                }
                                            }
                                        }
                                        if (c53998QlG.A06()) {
                                            int i32 = c53998QlG.A00;
                                            if (i32 > 0) {
                                                c53998QlG.A05(8 - i32);
                                            }
                                            C52672PrQ c52672PrQA042 = AbstractC54069Qnd.A04(c52672PrQA04, c53998QlG, iA035, false);
                                            boolean zA066 = c53998QlG.A06();
                                            boolean[] zArr = new boolean[16];
                                            int i33 = 0;
                                            int i34 = 0;
                                            do {
                                                boolean zA067 = c53998QlG.A06();
                                                zArr[i34] = zA067;
                                                if (zA067) {
                                                    i33++;
                                                }
                                                i34++;
                                            } while (i34 < 16);
                                            if (i33 != 0 && zArr[1]) {
                                                int[] iArr4 = new int[i33];
                                                for (int i35 = 0; i35 < i33 - (zA066 ? 1 : 0); i35++) {
                                                    iArr4[i35] = c53998QlG.A03(3);
                                                }
                                                int[] iArr5 = new int[i33 + 1];
                                                if (zA066) {
                                                    for (int i36 = 1; i36 < i33; i36++) {
                                                        for (int i37 = 0; i37 < i36; i37++) {
                                                            iArr5[i36] = iArr5[i36] + iArr4[i37] + 1;
                                                        }
                                                    }
                                                    iArr5[i33] = 6;
                                                }
                                                int[][] iArr6 = (int[][]) Array.newInstance((Class<?>) cls, iA034, i33);
                                                int[] iArr7 = new int[iA034];
                                                iArr7[0] = 0;
                                                boolean zA068 = c53998QlG.A06();
                                                for (int i38 = 1; i38 < iA034; i38++) {
                                                    if (zA068) {
                                                        iArr7[i38] = c53998QlG.A03(6);
                                                    } else {
                                                        iArr7[i38] = i38;
                                                    }
                                                    int i39 = 0;
                                                    if (zA066) {
                                                        while (i39 < i33) {
                                                            iArr6[i38][i39] = (iArr7[i38] & ((1 << iArr5[r42]) - 1)) >> iArr5[i39];
                                                            i39++;
                                                        }
                                                    } else {
                                                        while (i39 < i33) {
                                                            iArr6[i38][i39] = c53998QlG.A03(iArr4[i39] + 1);
                                                            i39++;
                                                        }
                                                    }
                                                }
                                                int[] iArr8 = new int[i26];
                                                int i40 = 1;
                                                for (int i41 = 0; i41 < iA034; i41++) {
                                                    iArr8[iArr7[i41]] = -1;
                                                    int i42 = 0;
                                                    int i43 = 0;
                                                    do {
                                                        if (zArr[i42]) {
                                                            if (i42 == 1) {
                                                                iArr8[iArr7[i41]] = iArr6[i41][i43];
                                                            }
                                                            i43++;
                                                        }
                                                        i42++;
                                                    } while (i42 < 16);
                                                    if (i41 > 0) {
                                                        int i44 = 0;
                                                        while (true) {
                                                            if (iArr8[iArr7[i41]] == iArr8[iArr7[i44]]) {
                                                                break;
                                                            }
                                                            i44++;
                                                            if (i44 >= i41) {
                                                                i40++;
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                                int iA037 = c53998QlG.A03(4);
                                                if (i40 >= 2 && iA037 != 0) {
                                                    int[] iArr9 = new int[i40];
                                                    int i45 = 0;
                                                    do {
                                                        iArr9[i45] = c53998QlG.A03(iA037);
                                                        i45++;
                                                    } while (i45 < i40);
                                                    int[] iArr10 = new int[i26];
                                                    for (int i46 = 0; i46 < iA034; i46++) {
                                                        iArr10[Math.min(iArr7[i46], iA036)] = i46;
                                                    }
                                                    ImmutableList.Builder builder = ImmutableList.builder();
                                                    int iA0C = 0;
                                                    while (iA0C <= iA036) {
                                                        int iMin = Math.min(iArr8[iA0C], i40 - 1);
                                                        int i47 = iMin >= 0 ? iArr9[iMin] : -1;
                                                        int i48 = iArr10[iA0C];
                                                        C52489PoG c52489PoG = new C52489PoG();
                                                        c52489PoG.A00 = i48;
                                                        c52489PoG.A01 = i47;
                                                        iA0C = AbstractC50863Ofy.A0C(builder, c52489PoG, iA0C);
                                                    }
                                                    ImmutableList immutableListBuild = builder.build();
                                                    if (((C52489PoG) immutableListBuild.get(0)).A01 != -1) {
                                                        int i49 = 1;
                                                        while (true) {
                                                            int i50 = i49;
                                                            if (i50 > iA036) {
                                                                break;
                                                            }
                                                            if (((C52489PoG) immutableListBuild.get(i50)).A01 == -1) {
                                                                i49++;
                                                            } else if (i49 != -1) {
                                                                Class cls2 = Boolean.TYPE;
                                                                boolean[][] zArr2 = (boolean[][]) Array.newInstance((Class<?>) cls2, iA034, iA034);
                                                                boolean[][] zArr3 = (boolean[][]) Array.newInstance((Class<?>) cls2, iA034, iA034);
                                                                for (int i51 = 1; i51 < iA034; i51++) {
                                                                    for (int i52 = 0; i52 < i51; i52++) {
                                                                        boolean[] zArr4 = zArr2[i51];
                                                                        boolean[] zArr5 = zArr3[i51];
                                                                        boolean zA069 = c53998QlG.A06();
                                                                        zArr5[i52] = zA069;
                                                                        zArr4[i52] = zA069;
                                                                    }
                                                                }
                                                                for (int i53 = 1; i53 < iA034; i53++) {
                                                                    for (int i54 = 0; i54 < iA034 - 1; i54++) {
                                                                        int i55 = 0;
                                                                        while (true) {
                                                                            if (i55 < i53) {
                                                                                boolean[] zArr6 = zArr3[i53];
                                                                                if (zArr6[i55] && zArr3[i55][i54]) {
                                                                                    zArr6[i54] = true;
                                                                                    break;
                                                                                }
                                                                                i55++;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                int[] iArr11 = new int[i26];
                                                                for (int i56 = 0; i56 < iA034; i56++) {
                                                                    int i57 = 0;
                                                                    for (int i58 = 0; i58 < i56; i58++) {
                                                                        i57 += zArr2[i56][i58] ? 1 : 0;
                                                                    }
                                                                    iArr11[iArr7[i56]] = i57;
                                                                }
                                                                int i59 = 0;
                                                                for (int i60 = 0; i60 < iA034; i60++) {
                                                                    if (iArr11[iArr7[i60]] == 0) {
                                                                        i59++;
                                                                    }
                                                                }
                                                                if (i59 <= 1) {
                                                                    int[] iArr12 = new int[iA034];
                                                                    int[] iArr13 = new int[iA002];
                                                                    if (c53998QlG.A06()) {
                                                                        for (int i61 = 0; i61 < iA034; i61++) {
                                                                            iArr12[i61] = c53998QlG.A03(3);
                                                                        }
                                                                    } else {
                                                                        Arrays.fill(iArr12, 0, iA034, iA035);
                                                                    }
                                                                    for (int i62 = 0; i62 < iA002; i62++) {
                                                                        int iMax = 0;
                                                                        for (int i63 = 0; i63 < iArr2[i62]; i63++) {
                                                                            iMax = Math.max(iMax, iArr12[((C52489PoG) immutableListBuild.get(iArr[i62][i63])).A00]);
                                                                        }
                                                                        iArr13[i62] = iMax + 1;
                                                                    }
                                                                    if (c53998QlG.A06()) {
                                                                        for (int i64 = 0; i64 < iA034 - 1; i64++) {
                                                                            for (int i65 = i64 + 1; i65 < iA034; i65++) {
                                                                                if (zArr2[i65][i64]) {
                                                                                    c53998QlG.A05(3);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    c53998QlG.A04();
                                                                    int iA004 = C53998QlG.A00(c53998QlG) + 1;
                                                                    ImmutableList.Builder builder2 = ImmutableList.builder();
                                                                    builder2.add((Object) c52672PrQA04);
                                                                    if (iA004 > 1) {
                                                                        builder2.add((Object) c52672PrQA042);
                                                                        for (int i66 = 2; i66 < iA004; i66++) {
                                                                            c52672PrQA042 = AbstractC54069Qnd.A04(c52672PrQA042, c53998QlG, iA035, c53998QlG.A06());
                                                                            builder2.add((Object) c52672PrQA042);
                                                                        }
                                                                    }
                                                                    ImmutableList immutableListBuild2 = builder2.build();
                                                                    int iA005 = C53998QlG.A00(c53998QlG) + iA002;
                                                                    if (iA005 <= iA002) {
                                                                        int iA038 = c53998QlG.A03(2);
                                                                        boolean[][] zArr7 = (boolean[][]) Array.newInstance((Class<?>) cls2, iA005, i26);
                                                                        int[] iArr14 = new int[iA005];
                                                                        int[] iArr15 = new int[iA005];
                                                                        for (int i67 = 0; i67 < iA002; i67++) {
                                                                            iArr14[i67] = 0;
                                                                            iArr15[i67] = iArr3[i67];
                                                                            if (iA038 == 0) {
                                                                                Arrays.fill(zArr7[i67], 0, iArr2[i67], true);
                                                                                iArr14[i67] = iArr2[i67];
                                                                            } else if (iA038 == 1) {
                                                                                int i68 = iArr3[i67];
                                                                                for (int i69 = 0; i69 < iArr2[i67]; i69++) {
                                                                                    zArr7[i67][i69] = AnonymousClass001.A1P(iArr[i67][i69], i68);
                                                                                }
                                                                                iArr14[i67] = 1;
                                                                            } else {
                                                                                zArr7[0][0] = true;
                                                                                iArr14[0] = 1;
                                                                            }
                                                                        }
                                                                        int[] iArr16 = new int[i26];
                                                                        boolean[][] zArr8 = (boolean[][]) Array.newInstance((Class<?>) cls2, iA005, i26);
                                                                        int i70 = 0;
                                                                        for (int i71 = 1; i71 < iA005; i71++) {
                                                                            if (iA038 == 2) {
                                                                                for (int i72 = 0; i72 < iArr2[i71]; i72++) {
                                                                                    boolean[] zArr9 = zArr7[i71];
                                                                                    boolean zA0610 = c53998QlG.A06();
                                                                                    zArr9[i72] = zA0610;
                                                                                    iArr14[i71] = iArr14[i71] + (zA0610 ? 1 : 0);
                                                                                    if (zA0610) {
                                                                                        iArr15[i71] = iArr[i71][i72];
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (i70 == 0 && iArr[i71][0] == 0) {
                                                                                if (zArr7[i71][0]) {
                                                                                    for (int i73 = 1; i73 < iArr2[i71]; i73++) {
                                                                                        if (iArr[i71][i73] == i49 && zArr7[i71][i49]) {
                                                                                            i70 = i71;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            for (int i74 = 0; i74 < iArr2[i71]; i74++) {
                                                                                if (iA004 > 1) {
                                                                                    zArr8[i71][i74] = zArr7[i71][i74];
                                                                                    int iA006 = AbstractC157647aN.A00(RoundingMode.CEILING, iA004);
                                                                                    if (!zArr8[i71][i74]) {
                                                                                        int i75 = ((C52489PoG) immutableListBuild.get(iArr[i71][i74])).A00;
                                                                                        int i76 = 0;
                                                                                        while (true) {
                                                                                            if (i76 >= i74) {
                                                                                                break;
                                                                                            }
                                                                                            if (zArr3[i75][((C52489PoG) immutableListBuild.get(iArr[i71][i76])).A00]) {
                                                                                                zArr8[i71][i74] = true;
                                                                                                break;
                                                                                            }
                                                                                            i76++;
                                                                                        }
                                                                                    }
                                                                                    if (zArr8[i71][i74]) {
                                                                                        if (i70 <= 0 || i71 != i70) {
                                                                                            c53998QlG.A05(iA006);
                                                                                        } else {
                                                                                            iArr16[i74] = c53998QlG.A03(iA006);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (iArr14[i71] == 1 && iArr11[iArr15[i71]] > 0) {
                                                                                c53998QlG.A04();
                                                                            }
                                                                        }
                                                                        if (i70 != 0) {
                                                                            int iA007 = C53998QlG.A00(c53998QlG) + 1;
                                                                            ImmutableList.Builder builderBuilderWithExpectedSize = ImmutableList.builderWithExpectedSize(iA007);
                                                                            int[] iArr17 = new int[iA034];
                                                                            int iA0C2 = 0;
                                                                            while (iA0C2 < iA007) {
                                                                                int iA039 = c53998QlG.A03(16);
                                                                                int iA0310 = c53998QlG.A03(16);
                                                                                if (c53998QlG.A06()) {
                                                                                    iA03 = c53998QlG.A03(2);
                                                                                    if (iA03 == 3) {
                                                                                        c53998QlG.A04();
                                                                                    }
                                                                                    iA032 = c53998QlG.A03(4);
                                                                                    iA033 = c53998QlG.A03(4);
                                                                                } else {
                                                                                    iA03 = 0;
                                                                                    iA032 = 0;
                                                                                    iA033 = 0;
                                                                                }
                                                                                if (c53998QlG.A06()) {
                                                                                    int iA008 = C53998QlG.A00(c53998QlG);
                                                                                    int iA009 = C53998QlG.A00(c53998QlG);
                                                                                    int iA0010 = C53998QlG.A00(c53998QlG);
                                                                                    int iA0011 = C53998QlG.A00(c53998QlG);
                                                                                    int i77 = 2;
                                                                                    if (iA03 != 1 && iA03 != 2) {
                                                                                        i77 = 1;
                                                                                    }
                                                                                    iA039 -= i77 * (iA008 + iA009);
                                                                                    iA0310 -= (iA03 == 1 ? 2 : 1) * (iA0010 + iA0011);
                                                                                }
                                                                                C52660Pr8 c52660Pr8 = new C52660Pr8();
                                                                                c52660Pr8.A02 = iA03;
                                                                                c52660Pr8.A01 = iA032;
                                                                                c52660Pr8.A00 = iA033;
                                                                                c52660Pr8.A04 = iA039;
                                                                                c52660Pr8.A03 = iA0310;
                                                                                iA0C2 = AbstractC50863Ofy.A0C(builderBuilderWithExpectedSize, c52660Pr8, iA0C2);
                                                                            }
                                                                            if (iA007 <= 1 || !c53998QlG.A06()) {
                                                                                for (int i78 = 1; i78 < iA034; i78++) {
                                                                                    iArr17[i78] = Math.min(i78, iA007 - 1);
                                                                                }
                                                                            } else {
                                                                                int iA0012 = AbstractC157647aN.A00(RoundingMode.CEILING, iA007);
                                                                                for (int i79 = 1; i79 < iA034; i79++) {
                                                                                    iArr17[i79] = c53998QlG.A03(iA0012);
                                                                                }
                                                                            }
                                                                            ImmutableList immutableListBuild3 = builderBuilderWithExpectedSize.build();
                                                                            C52491PoI c52491PoI = new C52491PoI();
                                                                            c52491PoI.A00 = ImmutableList.copyOf((Collection) immutableListBuild3);
                                                                            c52491PoI.A01 = iArr17;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c53998QlG.A05(2);
                                                                            for (int i80 = 1; i80 < iA034; i80++) {
                                                                                if (iArr11[iArr7[i80]] == 0) {
                                                                                    c53998QlG.A04();
                                                                                }
                                                                            }
                                                                            for (int i81 = 1; i81 < iA005; i81++) {
                                                                                boolean zA0611 = c53998QlG.A06();
                                                                                for (int i82 = 0; i82 < iArr13[i81]; i82++) {
                                                                                    if (i82 > 0) {
                                                                                        if (zA0611 && c53998QlG.A06()) {
                                                                                            for (i = 0; i < iArr2[i81]; i++) {
                                                                                                if (zArr8[i81][i]) {
                                                                                                    C53998QlG.A00(c53998QlG);
                                                                                                }
                                                                                            }
                                                                                            C53998QlG.A00(c53998QlG);
                                                                                            C53998QlG.A00(c53998QlG);
                                                                                        }
                                                                                    } else if (i82 == 0) {
                                                                                        while (i < iArr2[i81]) {
                                                                                        }
                                                                                        C53998QlG.A00(c53998QlG);
                                                                                        C53998QlG.A00(c53998QlG);
                                                                                    }
                                                                                }
                                                                            }
                                                                            int iA0013 = C53998QlG.A00(c53998QlG) + 2;
                                                                            if (c53998QlG.A06()) {
                                                                                c53998QlG.A05(iA0013);
                                                                            } else {
                                                                                for (int i83 = 1; i83 < iA034; i83++) {
                                                                                    for (int i84 = 0; i84 < i83; i84++) {
                                                                                        if (zArr2[i83][i84]) {
                                                                                            c53998QlG.A05(iA0013);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            int iA0014 = C53998QlG.A00(c53998QlG);
                                                                            for (int i85 = 1; i85 <= iA0014; i85++) {
                                                                                c53998QlG.A05(8);
                                                                            }
                                                                            if (c53998QlG.A06()) {
                                                                                int i86 = c53998QlG.A00;
                                                                                if (i86 > 0) {
                                                                                    c53998QlG.A05(8 - i86);
                                                                                }
                                                                                if (c53998QlG.A06() || c53998QlG.A06()) {
                                                                                    c53998QlG.A04();
                                                                                }
                                                                                boolean zA0612 = c53998QlG.A06();
                                                                                boolean zA0613 = c53998QlG.A06();
                                                                                if (zA0612 || zA0613) {
                                                                                    for (int i87 = 0; i87 < iA002; i87++) {
                                                                                        for (int i88 = 0; i88 < iArr13[i87]; i88++) {
                                                                                            boolean zA0614 = zA0612 ? c53998QlG.A06() : false;
                                                                                            boolean zA0615 = zA0613 ? c53998QlG.A06() : false;
                                                                                            if (zA0614) {
                                                                                                c53998QlG.A05(32);
                                                                                            }
                                                                                            if (zA0615) {
                                                                                                c53998QlG.A05(18);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                                boolean zA0616 = c53998QlG.A06();
                                                                                int iA0311 = zA0616 ? c53998QlG.A03(4) + 1 : iA034;
                                                                                ImmutableList.Builder builderBuilderWithExpectedSize2 = ImmutableList.builderWithExpectedSize(iA0311);
                                                                                int[] iArr18 = new int[iA034];
                                                                                int iA0C3 = 0;
                                                                                while (iA0C3 < iA0311) {
                                                                                    c53998QlG.A05(3);
                                                                                    int iA0015 = AbstractC165627oS.A00(c53998QlG.A06() ? 1 : 0);
                                                                                    int iA01 = C133286Oe.A01(c53998QlG.A03(8));
                                                                                    int iA02 = C133286Oe.A02(c53998QlG.A03(8));
                                                                                    c53998QlG.A05(8);
                                                                                    C52560PpT c52560PpT = new C52560PpT();
                                                                                    c52560PpT.A01 = iA01;
                                                                                    c52560PpT.A00 = iA0015;
                                                                                    c52560PpT.A02 = iA02;
                                                                                    iA0C3 = AbstractC50863Ofy.A0C(builderBuilderWithExpectedSize2, c52560PpT, iA0C3);
                                                                                }
                                                                                if (zA0616 && iA0311 > 1) {
                                                                                    for (int i89 = 0; i89 < iA034; i89++) {
                                                                                        iArr18[i89] = c53998QlG.A03(4);
                                                                                    }
                                                                                }
                                                                                ImmutableList immutableListBuild4 = builderBuilderWithExpectedSize2.build();
                                                                                c52492PoJ = new C52492PoJ();
                                                                                c52492PoJ.A00 = ImmutableList.copyOf((Collection) immutableListBuild4);
                                                                                c52492PoJ.A01 = iArr18;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            } else {
                                                                                c52492PoJ = null;
                                                                            }
                                                                            C52490PoH c52490PoH2 = new C52490PoH();
                                                                            c52490PoH2.A00 = ImmutableList.copyOf((Collection) immutableListBuild2);
                                                                            c52490PoH2.A01 = iArr16;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c52661Pr92 = new C52661Pr9();
                                                                            c52661Pr92.A01 = c52559PpSA03;
                                                                            c52661Pr92.A00 = ImmutableList.copyOf((Collection) immutableListBuild);
                                                                            c52661Pr92.A02 = c52490PoH2;
                                                                            c52661Pr92.A03 = c52491PoI;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        c52492PoJ = null;
                                                        c52661Pr92 = new C52661Pr9();
                                                        c52661Pr92.A01 = c52559PpSA03;
                                                        c52661Pr92.A00 = ImmutableList.m410of();
                                                        c52661Pr92.A02 = c52490PoH;
                                                        c52661Pr92.A03 = null;
                                                        c52661Pr92.A04 = c52492PoJ;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        c52492PoJ = null;
                                        c52661Pr92 = new C52661Pr9();
                                        c52661Pr92.A01 = c52559PpSA03;
                                        c52661Pr92.A00 = ImmutableList.m410of();
                                        c52661Pr92.A02 = c52490PoH;
                                        c52661Pr92.A03 = null;
                                        c52661Pr92.A04 = c52492PoJ;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                }
                            }
                        }
                    } else if (iA0B3 == 33) {
                        if (i23 == 0) {
                            C52727PsL c52727PsLA05 = AbstractC54069Qnd.A05(c52661Pr92, bArr, i24, i24 + iA0G3);
                            i12 = c52727PsLA05.A0B + 1;
                            i13 = c52727PsLA05.A08;
                            i14 = c52727PsLA05.A07;
                            i15 = c52727PsLA05.A02 + 8;
                            i16 = c52727PsLA05.A01 + 8;
                            i17 = c52727PsLA05.A05;
                            i18 = c52727PsLA05.A04;
                            i19 = c52727PsLA05.A06;
                            f = c52727PsLA05.A00;
                            i21 = c52727PsLA05.A0A;
                            if (c52727PsLA05.A0E != null) {
                                strA02 = CodecSpecificDataUtil.A02(c52727PsLA05.A0E.A05, c52727PsLA05.A0E.A03, c52727PsLA05.A0E.A02, c52727PsLA05.A0E.A01, c52727PsLA05.A0E.A00, c52727PsLA05.A0E.A04);
                            }
                        }
                    } else if (iA0B3 == 39 && i23 == 0) {
                        int i90 = i24 + iA0G3;
                        int i91 = i24 + 2;
                        while (true) {
                            i90--;
                            if (bArr[i90] == 0) {
                                if (i90 > i91) {
                                }
                            } else if (i90 > i91) {
                                C53998QlG c53998QlG2 = new C53998QlG(bArr, i91, i90 + 1);
                                while (true) {
                                    if (c53998QlG2.A07(16)) {
                                        int iA0312 = c53998QlG2.A03(8);
                                        int i92 = 0;
                                        while (iA0312 == 255) {
                                            i92 += 255;
                                            iA0312 = c53998QlG2.A03(8);
                                        }
                                        int i93 = i92 + iA0312;
                                        int iA0313 = c53998QlG2.A03(8);
                                        int i94 = 0;
                                        while (iA0313 == 255) {
                                            i94 += 255;
                                            iA0313 = c53998QlG2.A03(8);
                                        }
                                        int i95 = i94 + iA0313;
                                        if (i95 == 0 || !c53998QlG2.A07(i95)) {
                                            break;
                                        }
                                        if (i93 == 176) {
                                            int iA0016 = C53998QlG.A00(c53998QlG2);
                                            boolean zA0617 = c53998QlG2.A06();
                                            int iA0017 = zA0617 ? C53998QlG.A00(c53998QlG2) : 0;
                                            int iA0018 = C53998QlG.A00(c53998QlG2);
                                            int i96 = 0;
                                            int iA0019 = -1;
                                            while (true) {
                                                if (i96 <= iA0018) {
                                                    iA0019 = C53998QlG.A00(c53998QlG2);
                                                    C53998QlG.A00(c53998QlG2);
                                                    int iA0314 = c53998QlG2.A03(6);
                                                    if (iA0314 != 63) {
                                                        int i97 = iA0016 - 30;
                                                        if (iA0314 != 0) {
                                                            i97 = (iA0314 + iA0016) - 31;
                                                        }
                                                        c53998QlG2.A03(Math.max(0, i97));
                                                        if (zA0617) {
                                                            int iA0315 = c53998QlG2.A03(6);
                                                            if (iA0315 != 63) {
                                                                int i98 = iA0017 - 30;
                                                                if (iA0315 != 0) {
                                                                    i98 = (iA0315 + iA0017) - 31;
                                                                }
                                                                c53998QlG2.A03(Math.max(0, i98));
                                                            }
                                                        }
                                                        if (c53998QlG2.A06()) {
                                                            c53998QlG2.A05(10);
                                                        }
                                                        i96++;
                                                    }
                                                } else if (c52661Pr92 != null) {
                                                    i20 = 5;
                                                    if (iA0019 == ((C52489PoG) c52661Pr92.A00.get(0)).A01) {
                                                        i20 = 4;
                                                    }
                                                }
                                            }
                                        } else {
                                            c53998QlG2.A05(i95 * 8);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i11 = i24 + iA0G3;
                    c6oj.A0Y(iA0G3);
                }
            }
            List listEmptyList = i8 == 0 ? Collections.emptyList() : Collections.singletonList(bArr);
            QL2 ql2 = new QL2();
            ql2.A0E = listEmptyList;
            ql2.A0A = iA0B + 1;
            ql2.A09 = i12;
            ql2.A07 = i13;
            ql2.A06 = i14;
            ql2.A02 = i15;
            ql2.A01 = i16;
            ql2.A04 = i17;
            ql2.A03 = i18;
            ql2.A05 = i19;
            ql2.A0B = i20;
            ql2.A00 = f;
            ql2.A08 = i21;
            ql2.A0D = strA02;
            ql2.A0C = c52661Pr92;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return ql2;
        } catch (ArrayIndexOutOfBoundsException e) {
            throw AbstractC50864Ofz.A0Y(AbstractC10760Rg.A0Z("Error parsing", z ? "L-HEVC config" : "HEVC config"), e);
        }
    }
}
