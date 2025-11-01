package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.fragmentcreator.CommunitiesChatsDrawerFolderSectionFragmentCreator;
import com.facebook.messaging.friending.plugins.homedrawer.fragmentcreator.FriendRequestsFragmentCreator;
import com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel;
import com.facebook.messaging.marketplace.plugins.marketplacefolder.fragmentcreator.MarketplaceFragmentCreator;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.navigation.home.drawer.model.C0161x3417c634;
import com.facebook.messaging.navigation.home.drawer.model.CommunityDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DiscoverPublicChannelsDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.DrawerSnippetInfo;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.PublicChannelsInvitesDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.SpecialDrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.TravelDrawerFolderKey;
import com.facebook.messaging.navigation.plugins.communities.communitiesdrawerfragmentcreator.CommunitiesDrawerFragmentCreatorImplementation;
import com.facebook.messaging.navigation.plugins.travel.traveldrawerfragmentcreator.TravelDrawerFragmentCreatorImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.events.common.lifecycle.OnVisible;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6j6 */
/* loaded from: classes4.dex */
public final class C141206j6 {
    public final C273418w A00 = C273518x.A00(101295);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1201:0x0983  */
    /* JADX WARN: Removed duplicated region for block: B:1236:0x09fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1237:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:678:0x007d A[Catch: Exception -> 0x0087, all -> 0x008d, TRY_ENTER, TryCatch #29 {Exception -> 0x0087, blocks: (B:662:0x0046, B:664:0x004a, B:666:0x0050, B:674:0x006a, B:676:0x0073, B:679:0x0080, B:680:0x0084, B:678:0x007d, B:667:0x0055, B:669:0x005b, B:671:0x005f, B:672:0x0064), top: B:1281:0x0046, outer: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:691:0x00a1 A[Catch: all -> 0x0a25, TRY_LEAVE, TryCatch #2 {all -> 0x0a25, blocks: (B:659:0x0032, B:661:0x0036, B:677:0x007a, B:688:0x0098, B:685:0x008e, B:1245:0x0a13, B:1246:0x0a16, B:689:0x009b, B:691:0x00a1, B:693:0x00eb, B:1233:0x09f0, B:1242:0x0a08, B:696:0x00f5, B:698:0x00f9, B:726:0x0156, B:723:0x014c, B:727:0x0159, B:729:0x015d, B:1231:0x09e8, B:734:0x0198, B:736:0x019c, B:752:0x01e8, B:763:0x0203, B:760:0x01f9, B:764:0x0206, B:766:0x020a, B:815:0x0314, B:818:0x031e, B:820:0x0322, B:838:0x0374, B:849:0x038f, B:846:0x0385, B:850:0x0392, B:852:0x0396, B:857:0x03d9, B:860:0x03e3, B:862:0x03e7, B:890:0x0444, B:887:0x043a, B:891:0x0447, B:893:0x044b, B:898:0x0473, B:901:0x047d, B:903:0x0481, B:931:0x04ee, B:928:0x04e4, B:932:0x04f1, B:934:0x04f5, B:936:0x0512, B:939:0x051c, B:941:0x0520, B:965:0x05a5, B:981:0x05c7, B:978:0x05bd, B:982:0x05ca, B:984:0x05ce, B:1002:0x065c, B:1005:0x0666, B:1007:0x066a, B:1023:0x06af, B:1034:0x06ca, B:1031:0x06c0, B:1035:0x06cd, B:1037:0x06d1, B:1041:0x06e7, B:1047:0x0707, B:1049:0x070b, B:1077:0x0768, B:1074:0x075e, B:1078:0x076b, B:1080:0x076f, B:1085:0x07a8, B:1088:0x07b2, B:1090:0x07b6, B:1127:0x082b, B:1124:0x0821, B:1128:0x082e, B:1130:0x0832, B:1135:0x086b, B:1138:0x0875, B:1140:0x0879, B:1168:0x08d3, B:1165:0x08c9, B:1169:0x08d6, B:1171:0x08da, B:1176:0x0913, B:1179:0x091d, B:1181:0x0921, B:1220:0x09b3, B:1217:0x09a7, B:1221:0x09b6, B:1223:0x09ba, B:1228:0x09df, B:1091:0x07c4, B:1093:0x07c8, B:1095:0x07ce, B:1111:0x0807, B:1113:0x0810, B:1114:0x0812, B:1096:0x07d3, B:1098:0x07d9, B:1100:0x07dd, B:1101:0x07e2, B:1107:0x07fc, B:1104:0x07e8, B:1106:0x07f9, B:1118:0x0818, B:1119:0x081b, B:1121:0x081d, B:1122:0x081f, B:904:0x0492, B:906:0x0496, B:908:0x049c, B:918:0x04b9, B:920:0x04c2, B:922:0x04da, B:923:0x04dc, B:909:0x04a1, B:911:0x04a7, B:913:0x04ab, B:914:0x04b0, B:925:0x04e0, B:926:0x04e2, B:1182:0x092f, B:1184:0x0933, B:1186:0x0939, B:1202:0x0985, B:1204:0x098e, B:1206:0x0996, B:1207:0x0998, B:1187:0x093e, B:1189:0x0944, B:1191:0x0948, B:1192:0x094d, B:1198:0x097a, B:1195:0x0953, B:1197:0x0977, B:1211:0x099e, B:1212:0x09a1, B:1214:0x09a3, B:1215:0x09a5, B:737:0x01ad, B:739:0x01b1, B:741:0x01b7, B:749:0x01d1, B:751:0x01da, B:754:0x01ed, B:755:0x01f1, B:742:0x01bc, B:744:0x01c2, B:746:0x01c6, B:747:0x01cb, B:757:0x01f5, B:758:0x01f7, B:863:0x03f8, B:865:0x03fc, B:867:0x0402, B:877:0x041f, B:879:0x0428, B:881:0x0430, B:882:0x0432, B:868:0x0407, B:870:0x040d, B:872:0x0411, B:873:0x0416, B:884:0x0436, B:885:0x0438, B:942:0x052e, B:944:0x0532, B:946:0x0538, B:960:0x057f, B:962:0x0588, B:964:0x0590, B:967:0x05aa, B:968:0x05ae, B:947:0x053d, B:949:0x0543, B:951:0x0547, B:952:0x054c, B:958:0x0577, B:955:0x0552, B:957:0x0574, B:972:0x05b4, B:973:0x05b7, B:975:0x05b9, B:976:0x05bb, B:1008:0x067b, B:1010:0x067f, B:1012:0x0685, B:1020:0x069f, B:1022:0x06a8, B:1025:0x06b4, B:1026:0x06b8, B:1013:0x068a, B:1015:0x0690, B:1017:0x0694, B:1018:0x0699, B:1028:0x06bc, B:1029:0x06be, B:821:0x0333, B:823:0x0337, B:825:0x033d, B:833:0x0357, B:835:0x0360, B:837:0x0368, B:840:0x0379, B:841:0x037d, B:826:0x0342, B:828:0x0348, B:830:0x034c, B:831:0x0351, B:843:0x0381, B:844:0x0383, B:692:0x00aa, B:1240:0x0a06, B:730:0x0166, B:732:0x0172, B:733:0x0174, B:767:0x0213, B:769:0x021b, B:771:0x0223, B:772:0x022b, B:774:0x0231, B:776:0x023c, B:778:0x0242, B:780:0x0248, B:782:0x025d, B:783:0x025f, B:785:0x026b, B:786:0x026d, B:788:0x0277, B:789:0x027d, B:791:0x02a1, B:792:0x02a3, B:796:0x02b4, B:798:0x02bc, B:799:0x02c5, B:802:0x02e9, B:804:0x02ef, B:808:0x02f7, B:814:0x0307, B:1046:0x0706, B:1045:0x06fc, B:853:0x039f, B:855:0x03ab, B:856:0x03ad, B:894:0x0454, B:896:0x0458, B:897:0x045a, B:935:0x04fe, B:985:0x05d7, B:987:0x05dd, B:988:0x05df, B:990:0x05e7, B:996:0x0626, B:998:0x063f, B:1000:0x0643, B:995:0x0622, B:1001:0x0656, B:992:0x05f6, B:994:0x060c, B:1038:0x06da, B:1040:0x06e2, B:1044:0x06f1, B:1081:0x0778, B:1083:0x0784, B:1084:0x0786, B:1131:0x083b, B:1133:0x0847, B:1134:0x0849, B:1172:0x08e3, B:1174:0x08ef, B:1175:0x08f1, B:1224:0x09c3, B:1226:0x09c7, B:1227:0x09c9, B:1141:0x0887, B:1143:0x088b, B:1145:0x0891, B:1155:0x08ae, B:1157:0x08b7, B:1159:0x08bf, B:1160:0x08c1, B:1146:0x0896, B:1148:0x089c, B:1150:0x08a0, B:1151:0x08a5, B:1162:0x08c5, B:1163:0x08c7, B:699:0x010a, B:701:0x010e, B:703:0x0114, B:713:0x0131, B:715:0x013a, B:717:0x0142, B:718:0x0144, B:704:0x0119, B:706:0x011f, B:708:0x0123, B:709:0x0128, B:720:0x0148, B:721:0x014a, B:662:0x0046, B:664:0x004a, B:666:0x0050, B:674:0x006a, B:676:0x0073, B:679:0x0080, B:680:0x0084, B:678:0x007d, B:667:0x0055, B:669:0x005b, B:671:0x005f, B:672:0x0064, B:682:0x0088, B:683:0x008c, B:1050:0x071c, B:1052:0x0720, B:1054:0x0726, B:1064:0x0743, B:1066:0x074c, B:1068:0x0754, B:1069:0x0756, B:1055:0x072b, B:1057:0x0731, B:1059:0x0735, B:1060:0x073a, B:1071:0x075a, B:1072:0x075c), top: B:1254:0x0032, inners: #0, #1, #3, #13, #14, #15, #17, #19, #20, #21, #23, #24, #33 }] */
    /* JADX WARN: Removed duplicated region for block: B:696:0x00f5 A[Catch: all -> 0x0a25, TryCatch #2 {all -> 0x0a25, blocks: (B:659:0x0032, B:661:0x0036, B:677:0x007a, B:688:0x0098, B:685:0x008e, B:1245:0x0a13, B:1246:0x0a16, B:689:0x009b, B:691:0x00a1, B:693:0x00eb, B:1233:0x09f0, B:1242:0x0a08, B:696:0x00f5, B:698:0x00f9, B:726:0x0156, B:723:0x014c, B:727:0x0159, B:729:0x015d, B:1231:0x09e8, B:734:0x0198, B:736:0x019c, B:752:0x01e8, B:763:0x0203, B:760:0x01f9, B:764:0x0206, B:766:0x020a, B:815:0x0314, B:818:0x031e, B:820:0x0322, B:838:0x0374, B:849:0x038f, B:846:0x0385, B:850:0x0392, B:852:0x0396, B:857:0x03d9, B:860:0x03e3, B:862:0x03e7, B:890:0x0444, B:887:0x043a, B:891:0x0447, B:893:0x044b, B:898:0x0473, B:901:0x047d, B:903:0x0481, B:931:0x04ee, B:928:0x04e4, B:932:0x04f1, B:934:0x04f5, B:936:0x0512, B:939:0x051c, B:941:0x0520, B:965:0x05a5, B:981:0x05c7, B:978:0x05bd, B:982:0x05ca, B:984:0x05ce, B:1002:0x065c, B:1005:0x0666, B:1007:0x066a, B:1023:0x06af, B:1034:0x06ca, B:1031:0x06c0, B:1035:0x06cd, B:1037:0x06d1, B:1041:0x06e7, B:1047:0x0707, B:1049:0x070b, B:1077:0x0768, B:1074:0x075e, B:1078:0x076b, B:1080:0x076f, B:1085:0x07a8, B:1088:0x07b2, B:1090:0x07b6, B:1127:0x082b, B:1124:0x0821, B:1128:0x082e, B:1130:0x0832, B:1135:0x086b, B:1138:0x0875, B:1140:0x0879, B:1168:0x08d3, B:1165:0x08c9, B:1169:0x08d6, B:1171:0x08da, B:1176:0x0913, B:1179:0x091d, B:1181:0x0921, B:1220:0x09b3, B:1217:0x09a7, B:1221:0x09b6, B:1223:0x09ba, B:1228:0x09df, B:1091:0x07c4, B:1093:0x07c8, B:1095:0x07ce, B:1111:0x0807, B:1113:0x0810, B:1114:0x0812, B:1096:0x07d3, B:1098:0x07d9, B:1100:0x07dd, B:1101:0x07e2, B:1107:0x07fc, B:1104:0x07e8, B:1106:0x07f9, B:1118:0x0818, B:1119:0x081b, B:1121:0x081d, B:1122:0x081f, B:904:0x0492, B:906:0x0496, B:908:0x049c, B:918:0x04b9, B:920:0x04c2, B:922:0x04da, B:923:0x04dc, B:909:0x04a1, B:911:0x04a7, B:913:0x04ab, B:914:0x04b0, B:925:0x04e0, B:926:0x04e2, B:1182:0x092f, B:1184:0x0933, B:1186:0x0939, B:1202:0x0985, B:1204:0x098e, B:1206:0x0996, B:1207:0x0998, B:1187:0x093e, B:1189:0x0944, B:1191:0x0948, B:1192:0x094d, B:1198:0x097a, B:1195:0x0953, B:1197:0x0977, B:1211:0x099e, B:1212:0x09a1, B:1214:0x09a3, B:1215:0x09a5, B:737:0x01ad, B:739:0x01b1, B:741:0x01b7, B:749:0x01d1, B:751:0x01da, B:754:0x01ed, B:755:0x01f1, B:742:0x01bc, B:744:0x01c2, B:746:0x01c6, B:747:0x01cb, B:757:0x01f5, B:758:0x01f7, B:863:0x03f8, B:865:0x03fc, B:867:0x0402, B:877:0x041f, B:879:0x0428, B:881:0x0430, B:882:0x0432, B:868:0x0407, B:870:0x040d, B:872:0x0411, B:873:0x0416, B:884:0x0436, B:885:0x0438, B:942:0x052e, B:944:0x0532, B:946:0x0538, B:960:0x057f, B:962:0x0588, B:964:0x0590, B:967:0x05aa, B:968:0x05ae, B:947:0x053d, B:949:0x0543, B:951:0x0547, B:952:0x054c, B:958:0x0577, B:955:0x0552, B:957:0x0574, B:972:0x05b4, B:973:0x05b7, B:975:0x05b9, B:976:0x05bb, B:1008:0x067b, B:1010:0x067f, B:1012:0x0685, B:1020:0x069f, B:1022:0x06a8, B:1025:0x06b4, B:1026:0x06b8, B:1013:0x068a, B:1015:0x0690, B:1017:0x0694, B:1018:0x0699, B:1028:0x06bc, B:1029:0x06be, B:821:0x0333, B:823:0x0337, B:825:0x033d, B:833:0x0357, B:835:0x0360, B:837:0x0368, B:840:0x0379, B:841:0x037d, B:826:0x0342, B:828:0x0348, B:830:0x034c, B:831:0x0351, B:843:0x0381, B:844:0x0383, B:692:0x00aa, B:1240:0x0a06, B:730:0x0166, B:732:0x0172, B:733:0x0174, B:767:0x0213, B:769:0x021b, B:771:0x0223, B:772:0x022b, B:774:0x0231, B:776:0x023c, B:778:0x0242, B:780:0x0248, B:782:0x025d, B:783:0x025f, B:785:0x026b, B:786:0x026d, B:788:0x0277, B:789:0x027d, B:791:0x02a1, B:792:0x02a3, B:796:0x02b4, B:798:0x02bc, B:799:0x02c5, B:802:0x02e9, B:804:0x02ef, B:808:0x02f7, B:814:0x0307, B:1046:0x0706, B:1045:0x06fc, B:853:0x039f, B:855:0x03ab, B:856:0x03ad, B:894:0x0454, B:896:0x0458, B:897:0x045a, B:935:0x04fe, B:985:0x05d7, B:987:0x05dd, B:988:0x05df, B:990:0x05e7, B:996:0x0626, B:998:0x063f, B:1000:0x0643, B:995:0x0622, B:1001:0x0656, B:992:0x05f6, B:994:0x060c, B:1038:0x06da, B:1040:0x06e2, B:1044:0x06f1, B:1081:0x0778, B:1083:0x0784, B:1084:0x0786, B:1131:0x083b, B:1133:0x0847, B:1134:0x0849, B:1172:0x08e3, B:1174:0x08ef, B:1175:0x08f1, B:1224:0x09c3, B:1226:0x09c7, B:1227:0x09c9, B:1141:0x0887, B:1143:0x088b, B:1145:0x0891, B:1155:0x08ae, B:1157:0x08b7, B:1159:0x08bf, B:1160:0x08c1, B:1146:0x0896, B:1148:0x089c, B:1150:0x08a0, B:1151:0x08a5, B:1162:0x08c5, B:1163:0x08c7, B:699:0x010a, B:701:0x010e, B:703:0x0114, B:713:0x0131, B:715:0x013a, B:717:0x0142, B:718:0x0144, B:704:0x0119, B:706:0x011f, B:708:0x0123, B:709:0x0128, B:720:0x0148, B:721:0x014a, B:662:0x0046, B:664:0x004a, B:666:0x0050, B:674:0x006a, B:676:0x0073, B:679:0x0080, B:680:0x0084, B:678:0x007d, B:667:0x0055, B:669:0x005b, B:671:0x005f, B:672:0x0064, B:682:0x0088, B:683:0x008c, B:1050:0x071c, B:1052:0x0720, B:1054:0x0726, B:1064:0x0743, B:1066:0x074c, B:1068:0x0754, B:1069:0x0756, B:1055:0x072b, B:1057:0x0731, B:1059:0x0735, B:1060:0x073a, B:1071:0x075a, B:1072:0x075c), top: B:1254:0x0032, inners: #0, #1, #3, #13, #14, #15, #17, #19, #20, #21, #23, #24, #33 }] */
    /* JADX WARN: Removed duplicated region for block: B:817:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:996:0x0626 A[Catch: Exception -> 0x0a05, all -> 0x0a07, TryCatch #30 {Exception -> 0x0a05, blocks: (B:692:0x00aa, B:730:0x0166, B:732:0x0172, B:733:0x0174, B:767:0x0213, B:769:0x021b, B:771:0x0223, B:772:0x022b, B:774:0x0231, B:776:0x023c, B:778:0x0242, B:780:0x0248, B:782:0x025d, B:783:0x025f, B:785:0x026b, B:786:0x026d, B:788:0x0277, B:789:0x027d, B:791:0x02a1, B:792:0x02a3, B:796:0x02b4, B:798:0x02bc, B:799:0x02c5, B:802:0x02e9, B:804:0x02ef, B:808:0x02f7, B:814:0x0307, B:1046:0x0706, B:1045:0x06fc, B:853:0x039f, B:855:0x03ab, B:856:0x03ad, B:894:0x0454, B:896:0x0458, B:897:0x045a, B:935:0x04fe, B:985:0x05d7, B:987:0x05dd, B:988:0x05df, B:990:0x05e7, B:996:0x0626, B:998:0x063f, B:1000:0x0643, B:995:0x0622, B:1001:0x0656, B:992:0x05f6, B:994:0x060c, B:1038:0x06da, B:1040:0x06e2, B:1044:0x06f1, B:1081:0x0778, B:1083:0x0784, B:1084:0x0786, B:1131:0x083b, B:1133:0x0847, B:1134:0x0849, B:1172:0x08e3, B:1174:0x08ef, B:1175:0x08f1, B:1224:0x09c3, B:1226:0x09c7, B:1227:0x09c9), top: B:1276:0x009f, outer: #20 }] */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Fragment A00(FbUserSession fbUserSession, BRJ brj) {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        boolean zBooleanValue;
        Boolean bool;
        Object obj3;
        Boolean boolBZU;
        Fragment c23376B5x;
        long j2;
        boolean zBooleanValue2;
        Boolean bool2;
        Boolean boolBZU2;
        boolean zA00;
        Boolean bool3;
        Object obj4;
        Boolean boolBZU3;
        boolean zBooleanValue3;
        Boolean bool4;
        Object obj5;
        Boolean boolBZU4;
        boolean zA002;
        Boolean bool5;
        Object obj6;
        Boolean boolBZU5;
        boolean zA003;
        Boolean bool6;
        Object obj7;
        Boolean boolBZU6;
        Bundle bundleA0G;
        String str;
        boolean zA004;
        Boolean bool7;
        C4H2 c4h2;
        Object obj8;
        Boolean boolBZU7;
        boolean zA005;
        Boolean bool8;
        Object obj9;
        Object obj10;
        String str2;
        Boolean boolBZU8;
        boolean zA006;
        Boolean bool9;
        Object obj11;
        Object obj12;
        String str3;
        Boolean boolBZU9;
        ArrayList arrayListA0t;
        boolean z;
        boolean zA007;
        Boolean bool10;
        String str4;
        Object obj13;
        String str5;
        Boolean boolBZU10;
        boolean zA008;
        Boolean bool11;
        Object obj14;
        Object obj15;
        String str6;
        Boolean boolBZU11;
        boolean zA009;
        Boolean bool12;
        Object obj16;
        Boolean boolBZU12;
        C24750yX.A0G(fbUserSession, 0);
        DrawerFolderKey drawerFolderKey = brj.A03;
        C7XL c7xl = (C7XL) C1Y5.A00("com_facebook_messaging_navigation_plugins_interfaces_drawer_folder_fragmentcreator_HomeDrawerFolderFragmentCreatorInterfaceSpec", "All", new Object[]{fbUserSession, drawerFolderKey});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C7St c7St = c7xl.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c7St.A08;
        String strA00 = AnonymousClass000.A00(226);
        c1ye.A05("messaging.navigation.drawer.folder.fragmentcreator.HomeDrawerFolderFragmentCreatorInterfaceSpec", strA00);
        try {
            String str7 = "messaging.navigation.drawer.folder.fragmentcreator.HomeDrawerFolderFragmentCreatorInterfaceSpec";
            if (c7St.A0A == null) {
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye2 = c7St.A08;
                String strA002 = ECE.A00(2);
                c1ye2.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.fragmentcreator.CommunitiesChatsDrawerFolderSectionFragmentCreator");
                try {
                    try {
                        C4H2 c4h22 = c7St.A01;
                        if (c4h22 == null || (boolBZU12 = c4h22.BZU(strA002)) == null) {
                            int i2 = C1Y5.A00;
                            zA009 = (AbstractC69393Fo.A00 != i2 || (bool12 = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye2, atomicIntegerA15, i2) : bool12.booleanValue();
                        } else {
                            zA009 = boolBZU12.booleanValue();
                        }
                        if (zA009) {
                            DrawerFolderKey drawerFolderKey2 = c7St.A05;
                            C24750yX.A0G(drawerFolderKey2, 0);
                            if (drawerFolderKey2 instanceof C0161x3417c634) {
                                CommunitiesChatsDrawerFolderSectionFragmentCreator communitiesChatsDrawerFolderSectionFragmentCreator = new CommunitiesChatsDrawerFolderSectionFragmentCreator();
                                communitiesChatsDrawerFolderSectionFragmentCreator.A00 = drawerFolderKey2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c7St.A02 = communitiesChatsDrawerFolderSectionFragmentCreator;
                                obj16 = C1Y5.A02;
                            } else {
                                obj16 = C1Y5.A03;
                            }
                            c7St.A0A = obj16;
                            C18P.A17(c1ye2);
                            str7 = c1ye2;
                            obj = c7St.A0A;
                            obj2 = C1Y5.A03;
                            try {
                                try {
                                    if (obj == obj2) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.fragmentcreator.CommunitiesChatsDrawerFolderSectionFragmentCreator", strA00);
                                        CommunitiesChatsDrawerFolderSectionFragmentCreator communitiesChatsDrawerFolderSectionFragmentCreator2 = c7St.A02;
                                        C27797D4s c27797D4s = new C27797D4s();
                                        c27797D4s.A02(drawerFolderKey);
                                        ParcelableSecondaryData parcelableSecondaryDataA01 = A01(CKX.A0G, c27797D4s);
                                        C24750yX.A0K(communitiesChatsDrawerFolderSectionFragmentCreator2.A00, "null cannot be cast to non-null type com.facebook.messaging.navigation.home.drawer.model.CommunityChatsHomeDrawerFolderKey.StandAloneCommunityChatsDrawerFolderKey");
                                        HashSet hashSetA0x = AnonymousClass001.A0x();
                                        EnumC28011By enumC28011By = C0161x3417c634.A00;
                                        C2N6.A07(enumC28011By, "folderName");
                                        c23376B5x = C34491e2.A02(new C70203Jt(enumC28011By, ThreadKey.A09(-14L), parcelableSecondaryDataA01, null, brj.A06, AbstractC93764aE.A0e("folderName", hashSetA0x, hashSetA0x), true, true));
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } else {
                                        String str8 = str7;
                                        if (c7St.A09 == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye3 = c7St.A08;
                                            String strA003 = AbstractC165597oP.A00(31);
                                            c1ye3.A02("messaging.archivedchats.archive.fragmentcreator.ArchiveFragmentCreator");
                                            try {
                                                try {
                                                    C4H2 c4h23 = c7St.A01;
                                                    if (c4h23 == null || (boolBZU11 = c4h23.BZU(strA003)) == null) {
                                                        int i3 = C1Y5.A00;
                                                        if (AbstractC69383Fn.A00 != i3 || (bool11 = AbstractC69383Fn.A01) == null) {
                                                            zA008 = AbstractC69383Fn.A00(c1ye3, atomicIntegerA15, i3);
                                                            obj14 = i3;
                                                        } else {
                                                            zA008 = bool11.booleanValue();
                                                            obj14 = i3;
                                                        }
                                                    } else {
                                                        zA008 = boolBZU11.booleanValue();
                                                        obj14 = c4h23;
                                                    }
                                                    if (zA008) {
                                                        obj14 = c7St.A05;
                                                        C24750yX.A0G(obj14, 0);
                                                        if ((obj14 instanceof FolderNameDrawerFolderKey) && (obj14 = ((FolderNameDrawerFolderKey) obj14).A00) == EnumC28011By.A09) {
                                                            obj15 = C1Y5.A02;
                                                            str6 = obj14;
                                                        }
                                                        c7St.A09 = obj15;
                                                        C18P.A17(c1ye3);
                                                        str8 = str6;
                                                    }
                                                    obj15 = obj2;
                                                    str6 = obj14;
                                                    c7St.A09 = obj15;
                                                    C18P.A17(c1ye3);
                                                    str8 = str6;
                                                } catch (Exception e) {
                                                    c7St.A09 = obj2;
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye3.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                i = -1763805368;
                                                C0CT.A00(j, i);
                                                throw th;
                                            }
                                        }
                                        if (c7St.A09 != obj2) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.archivedchats.archive.fragmentcreator.ArchiveFragmentCreator", strA00);
                                            C27797D4s c27797D4s2 = new C27797D4s();
                                            c27797D4s2.A02(drawerFolderKey);
                                            CKX ckx = brj.A01;
                                            if (ckx == null) {
                                                ckx = CKX.A0I;
                                            }
                                            ParcelableSecondaryData parcelableSecondaryDataA012 = A01(ckx, c27797D4s2);
                                            HashSet hashSetA0x2 = AnonymousClass001.A0x();
                                            c23376B5x = C34491e2.A02(new C70203Jt(EnumC28011By.A09, null, parcelableSecondaryDataA012, null, brj.A06, AbstractC93764aE.A0e("folderName", hashSetA0x2, hashSetA0x2), true, true));
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            String str9 = str8;
                                            if (c7St.A0F == null) {
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye4 = c7St.A08;
                                                String strA004 = AbstractC165597oP.A00(18);
                                                c1ye4.A02("messaging.navigation.communities.communitiesdrawerfragmentcreator.CommunitiesDrawerFragmentCreatorImplementation");
                                                try {
                                                    try {
                                                        C4H2 c4h24 = c7St.A01;
                                                        if (c4h24 == 0 || (boolBZU10 = c4h24.BZU(strA004)) == null) {
                                                            int i4 = C1Y5.A00;
                                                            if (AbstractC33596FsE.A00 != i4 || (bool10 = AbstractC33596FsE.A01) == null) {
                                                                zA007 = AbstractC33596FsE.A00(c1ye4, atomicIntegerA15, i4);
                                                                str4 = i4;
                                                            } else {
                                                                zA007 = bool10.booleanValue();
                                                                str4 = i4;
                                                            }
                                                        } else {
                                                            zA007 = boolBZU10.booleanValue();
                                                            str4 = c4h24;
                                                        }
                                                        if (zA007) {
                                                            DrawerFolderKey drawerFolderKey3 = c7St.A05;
                                                            C24750yX.A0G(drawerFolderKey3, 0);
                                                            if (drawerFolderKey3 instanceof CommunityDrawerFolderKey) {
                                                                FbUserSession fbUserSession2 = c7St.A00;
                                                                C24750yX.A0G(fbUserSession2, 1);
                                                                CommunitiesDrawerFragmentCreatorImplementation communitiesDrawerFragmentCreatorImplementation = new CommunitiesDrawerFragmentCreatorImplementation();
                                                                communitiesDrawerFragmentCreatorImplementation.A00 = fbUserSession2;
                                                                communitiesDrawerFragmentCreatorImplementation.A01 = drawerFolderKey3;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                c7St.A06 = communitiesDrawerFragmentCreatorImplementation;
                                                                obj13 = C1Y5.A02;
                                                                str5 = communitiesDrawerFragmentCreatorImplementation;
                                                            }
                                                            c7St.A0F = obj13;
                                                            C18P.A17(c1ye4);
                                                            str9 = str5;
                                                        }
                                                        obj13 = obj2;
                                                        str5 = str4;
                                                        c7St.A0F = obj13;
                                                        C18P.A17(c1ye4);
                                                        str9 = str5;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        j = c1ye4.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } catch (Exception e2) {
                                                    c7St.A0F = obj2;
                                                    throw e2;
                                                }
                                            }
                                            if (c7St.A0F != obj2) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.navigation.communities.communitiesdrawerfragmentcreator.CommunitiesDrawerFragmentCreatorImplementation", strA00);
                                                CommunitiesDrawerFragmentCreatorImplementation communitiesDrawerFragmentCreatorImplementation2 = c7St.A06;
                                                DrawerFolderKey drawerFolderKey4 = communitiesDrawerFragmentCreatorImplementation2.A01;
                                                if (!(drawerFolderKey4 instanceof CommunityDrawerFolderKey)) {
                                                    throw C18P.A0d(brj, "CommunitiesDrawerFragmentCreatorImplementation should not have been called to create a fragment for ", AnonymousClass001.A0k());
                                                }
                                                CommunityDrawerFolderKey communityDrawerFolderKey = (CommunityDrawerFolderKey) drawerFolderKey4;
                                                List list = brj.A07;
                                                if (list != null) {
                                                    arrayListA0t = AnonymousClass001.A0t();
                                                    for (Object obj17 : list) {
                                                        DrawerSnippetInfo drawerSnippetInfo = (DrawerSnippetInfo) obj17;
                                                        if (drawerSnippetInfo.A02 && drawerSnippetInfo.A00 == C0RG.A0Y) {
                                                            arrayListA0t.add(obj17);
                                                        }
                                                    }
                                                } else {
                                                    arrayListA0t = null;
                                                }
                                                C27797D4s c27797D4s3 = new C27797D4s();
                                                String str10 = communityDrawerFolderKey.A02;
                                                long j3 = communityDrawerFolderKey.A00;
                                                HeterogeneousMap heterogeneousMap = brj.A04;
                                                C23974BVp c23974BVp = (C23974BVp) heterogeneousMap.A00(C23974BVp.A01);
                                                String str11 = c23974BVp != null ? c23974BVp.A00 : null;
                                                Integer num = brj.A05;
                                                BVr bVr = (BVr) heterogeneousMap.A00(BVr.A06);
                                                EnumC182918jA enumC182918jA = bVr != null ? bVr.A01 : null;
                                                BVn bVn = (BVn) heterogeneousMap.A00(BVn.A01);
                                                c27797D4s3.A02(new CommunityExtraData(enumC182918jA, communityDrawerFolderKey.A01, false, bVn != null ? Boolean.valueOf(bVn.A00) : null, num, null, str10, str11, j3));
                                                c27797D4s3.A02(communityDrawerFolderKey);
                                                CKX ckx2 = brj.A01;
                                                CKX ckx3 = ckx2;
                                                if (ckx2 == null) {
                                                    ckx3 = CKX.A0I;
                                                }
                                                c27797D4s3.A02(new FolderEntryPointDataModel(ckx3));
                                                if (arrayListA0t != null && (!arrayListA0t.isEmpty())) {
                                                    c27797D4s3.A02((Parcelable) arrayListA0t.get(0));
                                                }
                                                HashSet hashSetA0x3 = AnonymousClass001.A0x();
                                                EnumC28011By enumC28011By2 = EnumC28011By.A0E;
                                                HashSet hashSetA0e = AbstractC93764aE.A0e("folderName", hashSetA0x3, hashSetA0x3);
                                                ThreadKey threadKeyA09 = ThreadKey.A09(j3);
                                                String str12 = brj.A06;
                                                ParcelableSecondaryData parcelableSecondaryDataA013 = c27797D4s3.A01();
                                                if (ckx2 != CKX.A04) {
                                                    try {
                                                        C272118f.A01(101187);
                                                        if (!C34235GEb.A00(ckx2) || ckx2 == CKX.A07) {
                                                            C272118f.A01(99777);
                                                            z = true;
                                                            if (C124205t1.A01(communitiesDrawerFragmentCreatorImplementation2.A00)) {
                                                            }
                                                            c23376B5x = C34491e2.A02(new C70203Jt(enumC28011By2, threadKeyA09, parcelableSecondaryDataA013, null, str12, hashSetA0e, true, z));
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        }
                                                        z = false;
                                                        c23376B5x = C34491e2.A02(new C70203Jt(enumC28011By2, threadKeyA09, parcelableSecondaryDataA013, null, str12, hashSetA0e, true, z));
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                        }
                                                    } catch (Throwable th3) {
                                                        throw th3;
                                                    }
                                                } else {
                                                    z = false;
                                                    c23376B5x = C34491e2.A02(new C70203Jt(enumC28011By2, threadKeyA09, parcelableSecondaryDataA013, null, str12, hashSetA0e, true, z));
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                    }
                                                }
                                            } else {
                                                String str13 = str9;
                                                if (c7St.A0C == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    C1YE c1ye5 = c7St.A08;
                                                    String strA005 = AbstractC165597oP.A00(33);
                                                    c1ye5.A02("messaging.marketplace.marketplacefolder.fragmentcreator.MarketplaceFragmentCreator");
                                                    try {
                                                        try {
                                                            C4H2 c4h25 = c7St.A01;
                                                            if (c4h25 == null || (boolBZU9 = c4h25.BZU(strA005)) == null) {
                                                                int i5 = C1Y5.A00;
                                                                if (AbstractC182798ix.A00 != i5 || (bool9 = AbstractC182798ix.A01) == null) {
                                                                    zA006 = AbstractC182798ix.A00(c1ye5, atomicIntegerA15, i5);
                                                                    obj11 = i5;
                                                                } else {
                                                                    zA006 = bool9.booleanValue();
                                                                    obj11 = i5;
                                                                }
                                                            } else {
                                                                zA006 = boolBZU9.booleanValue();
                                                                obj11 = c4h25;
                                                            }
                                                            if (zA006) {
                                                                obj11 = c7St.A05;
                                                                C24750yX.A0G(obj11, 0);
                                                                if ((obj11 instanceof SpecialDrawerFolderKey) && (obj11 = ((SpecialDrawerFolderKey) obj11).A00) == C0RG.A00) {
                                                                    FbUserSession fbUserSession3 = c7St.A00;
                                                                    C24750yX.A0G(fbUserSession3, 1);
                                                                    MarketplaceFragmentCreator marketplaceFragmentCreator = new MarketplaceFragmentCreator();
                                                                    marketplaceFragmentCreator.A00 = fbUserSession3;
                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                    c7St.A04 = marketplaceFragmentCreator;
                                                                    obj12 = C1Y5.A02;
                                                                    str3 = marketplaceFragmentCreator;
                                                                }
                                                                c7St.A0C = obj12;
                                                                C18P.A17(c1ye5);
                                                                str13 = str3;
                                                            }
                                                            obj12 = obj2;
                                                            str3 = obj11;
                                                            c7St.A0C = obj12;
                                                            C18P.A17(c1ye5);
                                                            str13 = str3;
                                                        } catch (Exception e3) {
                                                            c7St.A0C = obj2;
                                                            throw e3;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        j = c1ye5.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                }
                                                if (c7St.A0C != obj2) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.marketplace.marketplacefolder.fragmentcreator.MarketplaceFragmentCreator", strA00);
                                                    C27797D4s c27797D4s4 = new C27797D4s();
                                                    c27797D4s4.A02(drawerFolderKey);
                                                    CKX ckx4 = brj.A01;
                                                    if (ckx4 == null) {
                                                        ckx4 = CKX.A0I;
                                                    }
                                                    ParcelableSecondaryData parcelableSecondaryDataA014 = A01(ckx4, c27797D4s4);
                                                    HashSet hashSetA0x4 = AnonymousClass001.A0x();
                                                    EnumC28011By enumC28011By3 = EnumC28011By.A0O;
                                                    HashSet hashSetA0e2 = AbstractC93764aE.A0e("folderName", hashSetA0x4, hashSetA0x4);
                                                    String str14 = brj.A06;
                                                    C24750yX.A0D(ThreadKey.A0B);
                                                    c23376B5x = C34491e2.A02(new C70203Jt(enumC28011By3, ThreadKey.A09(-12L), parcelableSecondaryDataA014, null, str14, hashSetA0e2, true, true));
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                } else {
                                                    String str15 = str13;
                                                    if (c7St.A0K == null) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        C1YE c1ye6 = c7St.A08;
                                                        String strA006 = AbstractC165597oP.A00(94);
                                                        c1ye6.A02("messaging.wellbeing.unknowncontact.messagerequests.homedrawer.fragmentcreator.MessageRequestsFragmentCreator");
                                                        try {
                                                            try {
                                                                C4H2 c4h26 = c7St.A01;
                                                                if (c4h26 == null || (boolBZU8 = c4h26.BZU(strA006)) == null) {
                                                                    int i6 = C1Y5.A00;
                                                                    if (AbstractC33620Fsf.A00 != i6 || (bool8 = AbstractC33620Fsf.A01) == null) {
                                                                        zA005 = AbstractC33620Fsf.A00(c1ye6, atomicIntegerA15, i6);
                                                                        obj9 = i6;
                                                                    } else {
                                                                        zA005 = bool8.booleanValue();
                                                                        obj9 = i6;
                                                                    }
                                                                } else {
                                                                    zA005 = boolBZU8.booleanValue();
                                                                    obj9 = c4h26;
                                                                }
                                                                if (zA005) {
                                                                    obj9 = c7St.A05;
                                                                    C24750yX.A0G(obj9, 0);
                                                                    if ((obj9 instanceof FolderNameDrawerFolderKey) && (obj9 = ((FolderNameDrawerFolderKey) obj9).A00) == EnumC28011By.A0V) {
                                                                        obj10 = C1Y5.A02;
                                                                        str2 = obj9;
                                                                    }
                                                                    c7St.A0K = obj10;
                                                                    C18P.A17(c1ye6);
                                                                    str15 = str2;
                                                                }
                                                                obj10 = obj2;
                                                                str2 = obj9;
                                                                c7St.A0K = obj10;
                                                                C18P.A17(c1ye6);
                                                                str15 = str2;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                j = c1ye6.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                    throw th;
                                                                }
                                                                i = -1763805368;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        } catch (Exception e4) {
                                                            c7St.A0K = obj2;
                                                            throw e4;
                                                        }
                                                    }
                                                    if (c7St.A0K != obj2) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye.A04("messaging.wellbeing.unknowncontact.messagerequests.homedrawer.fragmentcreator.MessageRequestsFragmentCreator", strA00);
                                                        CKX ckx5 = brj.A01;
                                                        if (ckx5 == null) {
                                                            ckx5 = CKX.A0I;
                                                        }
                                                        Bundle bundleA0G2 = C18N.A0G();
                                                        bundleA0G2.putString(C18M.A00(1580), ckx5.name());
                                                        c23376B5x = new MessageRequestsHomeFragment();
                                                        c23376B5x.setArguments(bundleA0G2);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    } else {
                                                        C1YE c1ye7 = str15;
                                                        if (c7St.A0I == null) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            C1YE c1ye8 = c7St.A08;
                                                            String strA007 = AbstractC165597oP.A00(90);
                                                            c1ye8.A02("messaging.publicchats.suggestedpublicchannels.drawerfragmentcreator.SuggestedPublicChannelsFragmentCreatorImplementation");
                                                            try {
                                                                try {
                                                                    C4H2 c4h27 = c7St.A01;
                                                                    if (c4h27 == null || (boolBZU7 = c4h27.BZU(strA007)) == null) {
                                                                        int i7 = C1Y5.A00;
                                                                        if (AbstractC156897Wy.A00 != i7 || (bool7 = AbstractC156897Wy.A01) == null) {
                                                                            zA004 = AbstractC156897Wy.A00(c1ye8, atomicIntegerA15, i7);
                                                                            c4h2 = i7;
                                                                        } else {
                                                                            zA004 = bool7.booleanValue();
                                                                            c4h2 = i7;
                                                                        }
                                                                    } else {
                                                                        zA004 = boolBZU7.booleanValue();
                                                                        c4h2 = c4h27;
                                                                    }
                                                                    if (zA004) {
                                                                        DrawerFolderKey drawerFolderKey5 = c7St.A05;
                                                                        C24750yX.A0G(drawerFolderKey5, 1);
                                                                        if ((drawerFolderKey5 instanceof DiscoverPublicChannelsDrawerFolderKey) && C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990786509638L)) {
                                                                            obj8 = C1Y5.A02;
                                                                        }
                                                                        c7St.A0I = obj8;
                                                                        C18P.A17(c1ye8);
                                                                        c1ye7 = c4h2;
                                                                    }
                                                                    obj8 = obj2;
                                                                    c7St.A0I = obj8;
                                                                    C18P.A17(c1ye8);
                                                                    c1ye7 = c4h2;
                                                                } catch (Exception e5) {
                                                                    c7St.A0I = obj2;
                                                                    throw e5;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                j = c1ye8.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                    throw th;
                                                                }
                                                                i = -1763805368;
                                                                C0CT.A00(j, i);
                                                                throw th;
                                                            }
                                                        }
                                                        if (c7St.A0I != obj2) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye.A04("messaging.publicchats.suggestedpublicchannels.drawerfragmentcreator.SuggestedPublicChannelsFragmentCreatorImplementation", strA00);
                                                            EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1G;
                                                            c23376B5x = new C23374B5v();
                                                            Bundle bundleA0G3 = C18N.A0G();
                                                            bundleA0G3.putSerializable("arg_entry_point", enumC28021Bz);
                                                            c23376B5x.setArguments(bundleA0G3);
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } else {
                                                            if (c7St.A0B == null) {
                                                                try {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye7 = c7St.A08;
                                                                    c1ye7.A02("messaging.friending.homedrawer.fragmentcreator.FriendRequestsFragmentCreator");
                                                                    try {
                                                                        C4H2 c4h28 = c7St.A01;
                                                                        if (c4h28 == null || (boolBZU = c4h28.BZU("com.facebook.messaging.friending.plugins.homedrawer.FriendRequestsHomeDrawerKillSwitch")) == null) {
                                                                            int i8 = C1Y5.A00;
                                                                            int i9 = AbstractC155457Ns.A00;
                                                                            if (i9 != i8 || (bool = AbstractC155457Ns.A01) == null) {
                                                                                if (AbstractC155457Ns.A01 == null || i9 != i8) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye7.A03("messaging.friending.homedrawer.FriendRequestsHomeDrawerKillSwitch");
                                                                                    try {
                                                                                        try {
                                                                                            AbstractC155457Ns.A01 = Boolean.valueOf(((C37601jo) C272118f.A01(66943)).A03(C18P.A0K()));
                                                                                            AbstractC155457Ns.A00 = i8;
                                                                                        } finally {
                                                                                        }
                                                                                    } catch (Exception e6) {
                                                                                        throw e6;
                                                                                    }
                                                                                }
                                                                                zBooleanValue = AbstractC155457Ns.A01.booleanValue();
                                                                            } else {
                                                                                zBooleanValue = bool.booleanValue();
                                                                            }
                                                                        } else {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            DrawerFolderKey drawerFolderKey6 = c7St.A05;
                                                                            C24750yX.A0G(drawerFolderKey6, 0);
                                                                            if ((drawerFolderKey6 instanceof FolderNameDrawerFolderKey) && ((FolderNameDrawerFolderKey) drawerFolderKey6).A00 == EnumC28011By.A0J) {
                                                                                FbUserSession fbUserSession4 = c7St.A00;
                                                                                C24750yX.A0G(fbUserSession4, 1);
                                                                                FriendRequestsFragmentCreator friendRequestsFragmentCreator = new FriendRequestsFragmentCreator();
                                                                                friendRequestsFragmentCreator.A00 = fbUserSession4;
                                                                                friendRequestsFragmentCreator.A01 = C273518x.A00(66942);
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                c7St.A03 = friendRequestsFragmentCreator;
                                                                                obj3 = C1Y5.A02;
                                                                            }
                                                                            c7St.A0B = obj3;
                                                                            C18P.A17(c1ye7);
                                                                        }
                                                                        obj3 = obj2;
                                                                        c7St.A0B = obj3;
                                                                        C18P.A17(c1ye7);
                                                                    } catch (Exception e7) {
                                                                        c7St.A0B = obj2;
                                                                        throw e7;
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    j = c1ye7.A00;
                                                                    if (!Systrace.A0F(j)) {
                                                                        throw th;
                                                                    }
                                                                    i = -1763805368;
                                                                    C0CT.A00(j, i);
                                                                    throw th;
                                                                }
                                                            }
                                                            if (c7St.A0B != obj2) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.friending.homedrawer.fragmentcreator.FriendRequestsFragmentCreator", strA00);
                                                                FriendRequestsFragmentCreator friendRequestsFragmentCreator2 = c7St.A03;
                                                                CKX ckx6 = brj.A01;
                                                                if (ckx6 == null) {
                                                                    ckx6 = CKX.A0I;
                                                                }
                                                                if (!AbstractC31971Xk.A00(brj.A00) || C1CO.A06().Ac4(18310721188157547L)) {
                                                                    C273418w.A0G(friendRequestsFragmentCreator2.A01);
                                                                    if (C18N.A1X(AbstractC93734aB.A0o(friendRequestsFragmentCreator2.A00, 0), 72341143483849294L)) {
                                                                        bundleA0G = C18N.A0G();
                                                                        bundleA0G.putString(AbstractC22351AkC.A00(316), ckx6.name());
                                                                        c23376B5x = new C23377B5y();
                                                                    } else {
                                                                        bundleA0G = C18N.A0G();
                                                                        bundleA0G.putString("FriendRequestsHomeFragment.friend_requests_folder_entry_point", ckx6.name());
                                                                        C7JS c7js = (C7JS) brj.A04.A00(C7JS.A01);
                                                                        if (c7js == null || (str = c7js.A00) == null) {
                                                                            c23376B5x = new B60();
                                                                        } else {
                                                                            c23376B5x = new B60();
                                                                            Bundle bundleA0G4 = C18N.A0G();
                                                                            bundleA0G4.putSerializable("user_id_key", str);
                                                                            c23376B5x.setArguments(bundleA0G4);
                                                                        }
                                                                    }
                                                                    c23376B5x.setArguments(bundleA0G);
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                }
                                                            } else {
                                                                if (c7St.A0G == null) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    C1YE c1ye9 = c7St.A08;
                                                                    String strA008 = AbstractC165597oP.A00(89);
                                                                    c1ye9.A02("messaging.navigation.travel.traveldrawerfragmentcreator.TravelDrawerFragmentCreatorImplementation");
                                                                    try {
                                                                        try {
                                                                            C4H2 c4h29 = c7St.A01;
                                                                            if (c4h29 == null || (boolBZU6 = c4h29.BZU(strA008)) == null) {
                                                                                int i10 = C1Y5.A00;
                                                                                zA003 = (AbstractC33601FsJ.A00 != i10 || (bool6 = AbstractC33601FsJ.A01) == null) ? AbstractC33601FsJ.A00(c1ye9, atomicIntegerA15, i10) : bool6.booleanValue();
                                                                            } else {
                                                                                zA003 = boolBZU6.booleanValue();
                                                                            }
                                                                            if (zA003) {
                                                                                DrawerFolderKey drawerFolderKey7 = c7St.A05;
                                                                                C24750yX.A0G(drawerFolderKey7, 0);
                                                                                if (drawerFolderKey7 instanceof TravelDrawerFolderKey) {
                                                                                    TravelDrawerFragmentCreatorImplementation travelDrawerFragmentCreatorImplementation = new TravelDrawerFragmentCreatorImplementation();
                                                                                    travelDrawerFragmentCreatorImplementation.A00 = drawerFolderKey7;
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    c7St.A07 = travelDrawerFragmentCreatorImplementation;
                                                                                    obj7 = C1Y5.A02;
                                                                                }
                                                                                c7St.A0G = obj7;
                                                                                C18P.A17(c1ye9);
                                                                            }
                                                                            obj7 = obj2;
                                                                            c7St.A0G = obj7;
                                                                            C18P.A17(c1ye9);
                                                                        } catch (Exception e8) {
                                                                            c7St.A0G = obj2;
                                                                            throw e8;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        j = c1ye9.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        i = -1763805368;
                                                                        C0CT.A00(j, i);
                                                                        throw th;
                                                                    }
                                                                }
                                                                if (c7St.A0G != obj2) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.navigation.travel.traveldrawerfragmentcreator.TravelDrawerFragmentCreatorImplementation", strA00);
                                                                    if (!(c7St.A07.A00 instanceof TravelDrawerFolderKey)) {
                                                                        throw C18P.A0d(brj, "TravelDrawerFragmentCreatorImplementation should not have been called to create a fragment for ", AnonymousClass001.A0k());
                                                                    }
                                                                    c23376B5x = new C23367B5n();
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else {
                                                                    if (c7St.A0J == null) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        C1YE c1ye10 = c7St.A08;
                                                                        String strA009 = AbstractC165597oP.A00(92);
                                                                        c1ye10.A02("messaging.support.supportfolder.fragmentcreator.SupportFolderFragmentCreatorImplementation");
                                                                        try {
                                                                            try {
                                                                                C4H2 c4h210 = c7St.A01;
                                                                                if (c4h210 == null || (boolBZU5 = c4h210.BZU(strA009)) == null) {
                                                                                    int i11 = C1Y5.A00;
                                                                                    zA002 = (AbstractC33611FsV.A00 != i11 || (bool5 = AbstractC33611FsV.A01) == null) ? AbstractC33611FsV.A00(c1ye10, atomicIntegerA15, i11) : bool5.booleanValue();
                                                                                } else {
                                                                                    zA002 = boolBZU5.booleanValue();
                                                                                }
                                                                                if (zA002) {
                                                                                    DrawerFolderKey drawerFolderKey8 = c7St.A05;
                                                                                    C24750yX.A0G(drawerFolderKey8, 0);
                                                                                    if ((drawerFolderKey8 instanceof FolderNameDrawerFolderKey) && ((FolderNameDrawerFolderKey) drawerFolderKey8).A00 == EnumC28011By.A0d) {
                                                                                        obj6 = C1Y5.A02;
                                                                                    }
                                                                                    c7St.A0J = obj6;
                                                                                    C18P.A17(c1ye10);
                                                                                }
                                                                                obj6 = obj2;
                                                                                c7St.A0J = obj6;
                                                                                C18P.A17(c1ye10);
                                                                            } catch (Throwable th9) {
                                                                                th = th9;
                                                                                j = c1ye10.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e9) {
                                                                            c7St.A0J = obj2;
                                                                            throw e9;
                                                                        }
                                                                    }
                                                                    if (c7St.A0J != obj2) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.support.supportfolder.fragmentcreator.SupportFolderFragmentCreatorImplementation", strA00);
                                                                        C27797D4s c27797D4s5 = new C27797D4s();
                                                                        c27797D4s5.A02(drawerFolderKey);
                                                                        CKX ckx7 = brj.A01;
                                                                        if (ckx7 == null) {
                                                                            ckx7 = CKX.A0I;
                                                                        }
                                                                        ParcelableSecondaryData parcelableSecondaryDataA015 = A01(ckx7, c27797D4s5);
                                                                        HashSet hashSetA0x5 = AnonymousClass001.A0x();
                                                                        c23376B5x = C34491e2.A02(new C70203Jt(EnumC28011By.A0d, null, parcelableSecondaryDataA015, null, brj.A06, AbstractC93764aE.A0e("folderName", hashSetA0x5, hashSetA0x5), true, true));
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } else {
                                                                        if (c7St.A0H == null) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            C1YE c1ye11 = c7St.A08;
                                                                            c1ye11.A02("messaging.publicchats.fragmentcreator.publicchannelinvitesdrawerfragmentcreator.PublicChannelInvitesDrawerFragmentCreatorImplementation");
                                                                            try {
                                                                                try {
                                                                                    C4H2 c4h211 = c7St.A01;
                                                                                    if (c4h211 == null || (boolBZU4 = c4h211.BZU("com.facebook.messaging.publicchats.plugins.fragmentcreator.PublicchatsFragmentcreatorKillSwitch")) == null) {
                                                                                        int i12 = C1Y5.A00;
                                                                                        int i13 = C7OZ.A00;
                                                                                        if (i13 != i12 || (bool4 = C7OZ.A01) == null) {
                                                                                            if (C7OZ.A01 == null || i13 != i12) {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye11.A03("messaging.publicchats.fragmentcreator.PublicchatsFragmentcreatorKillSwitch");
                                                                                                try {
                                                                                                    try {
                                                                                                        C7OZ.A01 = true;
                                                                                                        C7OZ.A00 = i12;
                                                                                                    } finally {
                                                                                                    }
                                                                                                } catch (Exception e10) {
                                                                                                    throw e10;
                                                                                                }
                                                                                            }
                                                                                            zBooleanValue3 = C7OZ.A01.booleanValue();
                                                                                        } else {
                                                                                            zBooleanValue3 = bool4.booleanValue();
                                                                                        }
                                                                                    } else {
                                                                                        zBooleanValue3 = boolBZU4.booleanValue();
                                                                                    }
                                                                                    if (zBooleanValue3) {
                                                                                        DrawerFolderKey drawerFolderKey9 = c7St.A05;
                                                                                        C24750yX.A0G(drawerFolderKey9, 0);
                                                                                        if (drawerFolderKey9 instanceof PublicChannelsInvitesDrawerFolderKey) {
                                                                                            obj5 = C1Y5.A02;
                                                                                        }
                                                                                        c7St.A0H = obj5;
                                                                                        C18P.A17(c1ye11);
                                                                                    }
                                                                                    obj5 = obj2;
                                                                                    c7St.A0H = obj5;
                                                                                    C18P.A17(c1ye11);
                                                                                } catch (Exception e11) {
                                                                                    c7St.A0H = obj2;
                                                                                    throw e11;
                                                                                }
                                                                            } catch (Throwable th10) {
                                                                                th = th10;
                                                                                j = c1ye11.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                        if (c7St.A0H != obj2) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.publicchats.fragmentcreator.publicchannelinvitesdrawerfragmentcreator.PublicChannelInvitesDrawerFragmentCreatorImplementation", strA00);
                                                                            C27797D4s c27797D4s6 = new C27797D4s();
                                                                            c27797D4s6.A02(drawerFolderKey);
                                                                            CKX ckx8 = brj.A01;
                                                                            if (ckx8 == null) {
                                                                                ckx8 = CKX.A0I;
                                                                            }
                                                                            ParcelableSecondaryData parcelableSecondaryDataA016 = A01(ckx8, c27797D4s6);
                                                                            HashSet hashSetA0x6 = AnonymousClass001.A0x();
                                                                            c23376B5x = C34491e2.A02(new C70203Jt(EnumC28011By.A0W, null, parcelableSecondaryDataA016, null, brj.A06, AbstractC93764aE.A0e("folderName", hashSetA0x6, hashSetA0x6), true, true));
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } else {
                                                                            if (c7St.A0E == null) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                C1YE c1ye12 = c7St.A08;
                                                                                c1ye12.A02("messaging.nativepagereply.spam.spamfolder.fragmentcreator.SpamFolderFragmentCreatorImplementation");
                                                                                try {
                                                                                    try {
                                                                                        C4H2 c4h212 = c7St.A01;
                                                                                        if (c4h212 == null || (boolBZU3 = c4h212.BZU("com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.SpamFolderKillSwitch")) == null) {
                                                                                            int i14 = C1Y5.A00;
                                                                                            zA00 = (AbstractC140116h4.A00 != i14 || (bool3 = AbstractC140116h4.A01) == null) ? AbstractC140116h4.A00(c1ye12, atomicIntegerA15, i14) : bool3.booleanValue();
                                                                                        } else {
                                                                                            zA00 = boolBZU3.booleanValue();
                                                                                        }
                                                                                        if (zA00) {
                                                                                            DrawerFolderKey drawerFolderKey10 = c7St.A05;
                                                                                            C24750yX.A0G(drawerFolderKey10, 0);
                                                                                            if ((drawerFolderKey10 instanceof FolderNameDrawerFolderKey) && ((FolderNameDrawerFolderKey) drawerFolderKey10).A00 == EnumC28011By.A0T) {
                                                                                                obj4 = C1Y5.A02;
                                                                                            }
                                                                                            c7St.A0E = obj4;
                                                                                            C18P.A17(c1ye12);
                                                                                        }
                                                                                        obj4 = obj2;
                                                                                        c7St.A0E = obj4;
                                                                                        C18P.A17(c1ye12);
                                                                                    } catch (Exception e12) {
                                                                                        c7St.A0E = obj2;
                                                                                        throw e12;
                                                                                    }
                                                                                } catch (Throwable th11) {
                                                                                    th = th11;
                                                                                    j = c1ye12.A00;
                                                                                    if (!Systrace.A0F(j)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i = -1763805368;
                                                                                    C0CT.A00(j, i);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                            if (c7St.A0E != obj2) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.nativepagereply.spam.spamfolder.fragmentcreator.SpamFolderFragmentCreatorImplementation", strA00);
                                                                                C27797D4s c27797D4s7 = new C27797D4s();
                                                                                c27797D4s7.A02(drawerFolderKey);
                                                                                CKX ckx9 = brj.A01;
                                                                                if (ckx9 == null) {
                                                                                    ckx9 = CKX.A0I;
                                                                                }
                                                                                ParcelableSecondaryData parcelableSecondaryDataA017 = A01(ckx9, c27797D4s7);
                                                                                HashSet hashSetA0x7 = AnonymousClass001.A0x();
                                                                                c23376B5x = C34491e2.A02(new C70203Jt(EnumC28011By.A0T, null, parcelableSecondaryDataA017, null, brj.A06, AbstractC93764aE.A0e("folderName", hashSetA0x7, hashSetA0x7), true, true));
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            } else {
                                                                                if (c7St.A0D == null) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    C1YE c1ye13 = c7St.A08;
                                                                                    c1ye13.A02("messaging.memories.homedrawer.fragmentcreator.MemoriesHomeFragmentCreator");
                                                                                    try {
                                                                                        try {
                                                                                            C4H2 c4h213 = c7St.A01;
                                                                                            if (c4h213 == null || (boolBZU2 = c4h213.BZU("com.facebook.messaging.memories.plugins.homedrawer.MemoriesHomeDrawerKillSwitch")) == null) {
                                                                                                int i15 = C1Y5.A00;
                                                                                                int i16 = C7O5.A00;
                                                                                                if (i16 != i15 || (bool2 = C7O5.A01) == null) {
                                                                                                    if (C7O5.A01 == null || i16 != i15) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye13.A03("messaging.memories.homedrawer.MemoriesHomeDrawerKillSwitch");
                                                                                                        try {
                                                                                                            try {
                                                                                                                FbUserSession fbUserSessionA02 = C1BN.A02();
                                                                                                                AbstractC272018e.A05(67996);
                                                                                                                C7O5.A01 = C18P.A0b(C1CO.A0B(fbUserSessionA02, 0), 36322525537455143L);
                                                                                                                C7O5.A00 = i15;
                                                                                                            } finally {
                                                                                                            }
                                                                                                        } catch (Exception e13) {
                                                                                                            throw e13;
                                                                                                        }
                                                                                                    }
                                                                                                    zBooleanValue2 = C7O5.A01.booleanValue();
                                                                                                } else {
                                                                                                    zBooleanValue2 = bool2.booleanValue();
                                                                                                }
                                                                                            } else {
                                                                                                zBooleanValue2 = boolBZU2.booleanValue();
                                                                                            }
                                                                                            if (zBooleanValue2) {
                                                                                                DrawerFolderKey drawerFolderKey11 = c7St.A05;
                                                                                                C24750yX.A0G(drawerFolderKey11, 0);
                                                                                                Object obj18 = ((drawerFolderKey11 instanceof FolderNameDrawerFolderKey) && ((FolderNameDrawerFolderKey) drawerFolderKey11).A00 == EnumC28011By.A0P) ? C1Y5.A02 : obj2;
                                                                                                c7St.A0D = obj18;
                                                                                                C18P.A17(c1ye13);
                                                                                            }
                                                                                        } catch (Exception e14) {
                                                                                            c7St.A0D = obj2;
                                                                                            throw e14;
                                                                                        }
                                                                                    } finally {
                                                                                        th = th;
                                                                                        j = c1ye13.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                        }
                                                                                        i = -1763805368;
                                                                                        C0CT.A00(j, i);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                if (c7St.A0D == obj2) {
                                                                                    c1ye.A00();
                                                                                    throw C18P.A0d(drawerFolderKey, "No fragment was provided for folder ", AnonymousClass001.A0k());
                                                                                }
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.memories.homedrawer.fragmentcreator.MemoriesHomeFragmentCreator", strA00);
                                                                                CKX ckx10 = brj.A01;
                                                                                if (ckx10 == null) {
                                                                                    ckx10 = CKX.A0I;
                                                                                }
                                                                                Bundle bundleA0G5 = C18N.A0G();
                                                                                bundleA0G5.putString("memories_folder_entry_point", ckx10.name());
                                                                                c23376B5x = new C23376B5x();
                                                                                c23376B5x.setArguments(bundleA0G5);
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    c1ye.A00();
                                    if (c23376B5x instanceof C4IY) {
                                        throw AnonymousClass001.A0P("Drawer folder fragments must implement the DrawerFolderFragment interface!");
                                    }
                                    return c23376B5x;
                                } catch (Exception e15) {
                                    throw e15;
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                if (!zA0F) {
                                    throw th;
                                }
                                i = 820237276;
                            }
                        }
                    } catch (Exception e16) {
                        c7St.A0A = C1Y5.A03;
                        throw e16;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    j = c1ye2.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    i = -1763805368;
                    C0CT.A00(j, i);
                    throw th;
                }
            } else {
                obj = c7St.A0A;
                obj2 = C1Y5.A03;
                if (obj == obj2) {
                }
                c1ye.A00();
                if (c23376B5x instanceof C4IY) {
                }
            }
            C0CT.A00(j, i);
            throw th;
        } catch (Throwable th14) {
            c1ye.A00();
            throw th14;
        }
    }

    public static ParcelableSecondaryData A01(CKX ckx, C27797D4s c27797D4s) {
        c27797D4s.A02(new FolderEntryPointDataModel(ckx));
        return c27797D4s.A01();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A02(Fragment fragment, FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (fragment instanceof C4IY) {
            C140096h2 c140096h2 = (C140096h2) C1C7.A05(fbUserSession, 101296);
            DrawerFolderKey drawerFolderKeyAkf = ((C4IY) fragment).Akf();
            if (drawerFolderKeyAkf != null) {
                C140096h2.A02("tap", "inbox_ia", "back_button_click", C140096h2.A00(drawerFolderKeyAkf), c140096h2.A04, 0L);
            }
        }
        if (fragment instanceof C4AH) {
            return ((C4AH) fragment).Bqr();
        }
        return false;
    }

    public final void A03(Fragment fragment, C0X0 c0x0, FbUserSession fbUserSession, Integer num, Integer num2, int i) {
        String str;
        String str2;
        C41681s6 c41681s6;
        C24750yX.A0G(fbUserSession, 0);
        ((EM2) AbstractC272018e.A05(101297)).A01();
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            str = "";
            if (iIntValue != 0 && iIntValue != 2) {
                throw C18N.A16();
            }
        } else {
            str = "chats_tab";
        }
        ((C140096h2) C1C7.A05(fbUserSession, 101296)).A03("tap", str);
        if (fragment instanceof AbstractC140106h3) {
            C22560Anf c22560Anf = (C22560Anf) ((AbstractC140106h3) fragment);
            C273418w.A0G(c22560Anf.A0A);
            if (!C34831en.A00()) {
                ComponentTree componentTree = c22560Anf.A1X().A00;
                if (componentTree == null || (c41681s6 = componentTree.A0V) == null || !c22560Anf.A1j()) {
                    EM2 em2A1Y = c22560Anf.A1Y();
                    if (c22560Anf.A00 == null) {
                        str2 = "fbUserSession";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    EM2.A00(em2A1Y, "ui_hierarchy_destroyed", (short) 87, false);
                } else {
                    c22560Anf.A0G = true;
                    C22560Anf.A04(c22560Anf, C0RG.A0N);
                    C27787D4e c27787D4e = c22560Anf.A0C;
                    float fA02 = c27787D4e.A02(C18N.A0F(c41681s6.A0C));
                    BVs bVs = new BVs();
                    bVs.A00 = fA02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C27787D4e.A01(c41681s6, c27787D4e, bVs, c27787D4e.A06);
                    InterfaceC875945w interfaceC875945w = ((AbstractC140106h3) c22560Anf).A0C;
                    if (interfaceC875945w == null) {
                        str2 = "publisher";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    interfaceC875945w.Cjl(OnVisible.A00);
                }
            }
        } else {
            if (!C0A8.A01(c0x0)) {
                EM2.A00((EM2) AbstractC272018e.A05(101297), "cannot_commit_stateful_fragment_transactions", (short) 3, false);
                return;
            }
            C0A7 c0a7 = new C0A7(c0x0);
            FolderNameDrawerFolderKey folderNameDrawerFolderKey = AbstractC140106h3.A0U;
            c0a7.A0S(C3E0.A00(), C18M.A00(87), i);
            c0a7.A06 = 0;
            c0a7.A06();
            if (C0A8.A00(c0x0)) {
                return;
            } else {
                c0x0.A0s();
            }
        }
        ((GRh) C273418w.A0D(this.A00)).A03(fbUserSession, num2);
    }
}
