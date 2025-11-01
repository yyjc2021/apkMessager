package com.facebook.ipc.inspiration.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.common.util.TriState;
import com.facebook.composer.media.ComposerMedia;
import com.facebook.composer.stories.camerarollinspiration.suggestions.model.SuggestionModel;
import com.facebook.composer.stories.camerarollinspiration.tryit.models.TryItSurfaceContext;
import com.facebook.crossposting.ipc.CxpDownstreamUseXpostMetadata;
import com.facebook.events.story.ipc.EventsInspirationConfiguration;
import com.facebook.goodwill.ipc.GoodwillInspirationComposerLoggingParams;
import com.facebook.graphql.model.GraphQLTextWithEntities;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixData;
import com.facebook.inspiration.capture.multicapture.remix.model.InspirationRemixableVideoAssetMetaData;
import com.facebook.inspiration.model.DownloadRemoteMediaInUEGModel;
import com.facebook.inspiration.model.InspirationEffect;
import com.facebook.inspiration.model.InspirationMultiCaptureState;
import com.facebook.inspiration.model.InspirationPostAction;
import com.facebook.inspiration.model.InspirationVideoEditingData;
import com.facebook.inspiration.model.InspirationVideoTemplate;
import com.facebook.inspiration.model.RemoteAutoCreatedReelMediaItem;
import com.facebook.inspiration.model.SuggestionComponentModel;
import com.facebook.inspiration.model.movableoverlay.InspirationInitialTextToolTextParams;
import com.facebook.inspiration.model.movableoverlay.InspirationOverlayParamsHolder;
import com.facebook.inspiration.reshare.ipc.ReshareToStoryMetadata;
import com.facebook.ipc.facecast.config.FacecastConfiguration;
import com.facebook.ipc.inspiration.config.memories.InspirationBirthdayModel;
import com.facebook.ipc.inspiration.config.memories.InspirationThenAndNowModel;
import com.facebook.ipc.inspiration.config.platform.PlatformCameraShareConfiguration;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22362AkN;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44809L6o;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC50865Og0;
import p000X.AbstractC50866Og1;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18M;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C38151ky;
import p000X.C4GG;
import p000X.C4MK;
import p000X.C4MV;
import p000X.C53574QOs;
import p000X.C53875Qhm;
import p000X.C54075Qnn;
import p000X.C54143QqF;
import p000X.ECJ;
import p000X.ECK;
import p000X.ECL;
import p000X.EnumC39391nP;
import p000X.EnumC52178Pei;
import p000X.EnumC52187Pes;
import p000X.EnumC52193Pey;
import p000X.EnumC52209Pfy;
import p000X.EnumC52241Phl;
import p000X.EnumC52256PjB;
import p000X.FLB;
import p000X.InterfaceC56099Rvp;
import p000X.Pe8;
import p000X.PeA;
import p000X.PeO;
import p000X.PeR;
import p000X.Pfm;
import p000X.Pg7;
import p000X.PhY;
import p000X.Pj7;
import p000X.QSo;
import redex.C$StoreFenceHelper;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class InspirationConfiguration implements Parcelable, InterfaceC56099Rvp {
    public static volatile TriState A3p;
    public static volatile Pg7 A3q;
    public static volatile EnumC52187Pes A3r;
    public static volatile PhY A3s;
    public static volatile InspirationPostAction A3t;
    public static volatile InspirationVideoEditingData A3u;
    public static volatile PeR A3v;
    public static volatile DisplayConfig A3w;
    public static volatile EditorConfig A3x;
    public static volatile EntrySurfaceConfig A3y;
    public static volatile FeedAttachmentConfig A3z;
    public static volatile InitialContentConfig A40;
    public static volatile PeA A41;
    public static volatile InspirationStartReason A42;
    public static volatile EnumC52178Pei A43;
    public static volatile NavigationConfig A44;
    public static volatile PublishingConfig A45;
    public static volatile TrackingConfig A46;
    public static volatile FLB A47;
    public static volatile ImmutableList A48;
    public static volatile ImmutableList A49;
    public static final Parcelable.Creator CREATOR = C54143QqF.A00(63);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public TriState A09;
    public SuggestionModel A0A;
    public TryItSurfaceContext A0B;
    public CxpDownstreamUseXpostMetadata A0C;
    public EventsInspirationConfiguration A0D;
    public GoodwillInspirationComposerLoggingParams A0E;
    public GraphQLTextWithEntities A0F;
    public GraphQLTextWithEntities A0G;
    public Pg7 A0H;
    public Pg7 A0I;
    public InspirationRemixData A0J;
    public EnumC52187Pes A0K;
    public PeO A0L;
    public DownloadRemoteMediaInUEGModel A0M;
    public PhY A0N;
    public InspirationMultiCaptureState A0O;
    public InspirationPostAction A0P;
    public InspirationVideoEditingData A0Q;
    public InspirationVideoTemplate A0R;
    public SuggestionComponentModel A0S;
    public InspirationInitialTextToolTextParams A0T;
    public ReshareToStoryMetadata A0U;
    public PeR A0V;
    public EnumC52241Phl A0W;
    public FacecastConfiguration A0X;
    public Pe8 A0Y;
    public DisplayConfig A0Z;
    public EditorConfig A0a;
    public EntrySurfaceConfig A0b;
    public FeedAttachmentConfig A0c;
    public InitialContentConfig A0d;
    public InspirationArAdsConfiguration A0e;
    public InspirationCameraConfiguration A0f;
    public PeA A0g;
    public EnumC52193Pey A0h;
    public InspirationDraftTrackingInfo A0i;
    public InspirationMultiCaptureReshootConfiguration A0j;
    public InspirationNUXConfiguration A0k;
    public InspirationPerfConfiguration A0l;
    public InspirationStartReason A0m;
    public EnumC52178Pei A0n;
    public InspirationStorySourceMetadata A0o;
    public NavigationConfig A0p;
    public PublishingConfig A0q;
    public TrackingConfig A0r;
    public InspirationBirthdayModel A0s;
    public InspirationThenAndNowModel A0t;
    public PlatformCameraShareConfiguration A0u;
    public FLB A0v;
    public ImmutableList A0w;
    public ImmutableList A0x;
    public ImmutableList A0y;
    public ImmutableList A0z;
    public ImmutableList A10;
    public ImmutableList A11;
    public ImmutableList A12;
    public ImmutableList A13;
    public ImmutableList A14;
    public ImmutableList A15;
    public ImmutableList A16;
    public ImmutableList A17;
    public ImmutableMap A18;
    public Float A19;
    public Integer A1A;
    public Integer A1B;
    public Integer A1C;
    public Long A1D;
    public String A1E;
    public String A1F;
    public String A1G;
    public String A1H;
    public String A1I;
    public String A1J;
    public String A1K;
    public String A1L;
    public String A1M;
    public String A1N;
    public String A1O;
    public String A1P;
    public String A1Q;
    public String A1R;
    public String A1S;
    public String A1T;
    public String A1U;
    public String A1V;
    public String A1W;
    public String A1X;
    public String A1Y;
    public String A1Z;
    public String A1a;
    public String A1b;
    public String A1c;
    public String A1d;
    public String A1e;
    public String A1f;
    public String A1g;
    public String A1h;
    public String A1i;
    public String A1j;
    public String A1k;
    public String A1l;
    public String A1m;
    public String A1n;
    public String A1o;
    public String A1p;
    public String A1q;
    public String A1r;
    public String A1s;
    public String A1t;
    public Set A1u;
    public boolean A1v;
    public boolean A1w;
    public boolean A1x;
    public boolean A1y;
    public boolean A1z;
    public boolean A20;
    public boolean A21;
    public boolean A22;
    public boolean A23;
    public boolean A24;
    public boolean A25;
    public boolean A26;
    public boolean A27;
    public boolean A28;
    public boolean A29;
    public boolean A2A;
    public boolean A2B;
    public boolean A2C;
    public boolean A2D;
    public boolean A2E;
    public boolean A2F;
    public boolean A2G;
    public boolean A2H;
    public boolean A2I;
    public boolean A2J;
    public boolean A2K;
    public boolean A2L;
    public boolean A2M;
    public boolean A2N;
    public boolean A2O;
    public boolean A2P;
    public boolean A2Q;
    public boolean A2R;
    public boolean A2S;
    public boolean A2T;
    public boolean A2U;
    public boolean A2V;
    public boolean A2W;
    public boolean A2X;
    public boolean A2Y;
    public boolean A2Z;
    public boolean A2a;
    public boolean A2b;
    public boolean A2c;
    public boolean A2d;
    public boolean A2e;
    public boolean A2f;
    public boolean A2g;
    public boolean A2h;
    public boolean A2i;
    public boolean A2j;
    public boolean A2k;
    public boolean A2l;
    public boolean A2m;
    public boolean A2n;
    public boolean A2o;
    public boolean A2p;
    public boolean A2q;
    public boolean A2r;
    public boolean A2s;
    public boolean A2t;
    public boolean A2u;
    public boolean A2v;
    public boolean A2w;
    public boolean A2x;
    public boolean A2y;
    public boolean A2z;
    public boolean A30;
    public boolean A31;
    public boolean A32;
    public boolean A33;
    public boolean A34;
    public boolean A35;
    public boolean A36;
    public boolean A37;
    public boolean A38;
    public boolean A39;
    public boolean A3A;
    public boolean A3B;
    public boolean A3C;
    public boolean A3D;
    public boolean A3E;
    public boolean A3F;
    public boolean A3G;
    public boolean A3H;
    public boolean A3I;
    public boolean A3J;
    public boolean A3K;
    public boolean A3L;
    public boolean A3M;
    public boolean A3N;
    public boolean A3O;
    public boolean A3P;
    public boolean A3Q;
    public boolean A3R;
    public boolean A3S;
    public boolean A3T;
    public boolean A3U;
    public boolean A3V;
    public boolean A3W;
    public boolean A3X;
    public boolean A3Y;
    public boolean A3Z;
    public boolean A3a;
    public boolean A3b;
    public boolean A3c;
    public boolean A3d;
    public boolean A3e;
    public boolean A3f;
    public boolean A3g;
    public boolean A3h;
    public boolean A3i;
    public boolean A3j;
    public boolean A3k;
    public boolean A3l;
    public boolean A3m;
    public boolean A3n;
    public boolean A3o;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:736:0x0018 A[Catch: Exception -> 0x103e, TryCatch #0 {Exception -> 0x103e, blocks: (B:732:0x0005, B:734:0x000d, B:735:0x0015, B:736:0x0018, B:740:0x0025, B:742:0x002d, B:743:0x0034, B:745:0x003c, B:746:0x0043, B:748:0x004b, B:749:0x0057, B:751:0x005f, B:752:0x0066, B:754:0x006e, B:755:0x0075, B:757:0x007d, B:758:0x0084, B:760:0x008c, B:761:0x0093, B:763:0x009b, B:764:0x00aa, B:766:0x00b2, B:767:0x00c1, B:769:0x00c9, B:770:0x00d1, B:772:0x00d9, B:773:0x00e1, B:775:0x00e9, B:776:0x00f1, B:778:0x00f9, B:779:0x0101, B:781:0x0109, B:782:0x0111, B:784:0x0119, B:785:0x0121, B:787:0x0129, B:788:0x0131, B:790:0x0139, B:791:0x0141, B:793:0x0149, B:794:0x0151, B:796:0x0159, B:797:0x0161, B:799:0x0169, B:800:0x0171, B:802:0x0179, B:803:0x0185, B:805:0x018d, B:806:0x0195, B:808:0x019d, B:809:0x01a5, B:811:0x01ae, B:812:0x01b6, B:814:0x01bf, B:815:0x01c7, B:817:0x01cf, B:818:0x01d7, B:820:0x01e0, B:821:0x01e8, B:823:0x01f0, B:1430:0x0fcd, B:824:0x0201, B:826:0x020a, B:827:0x0212, B:829:0x021a, B:830:0x0222, B:832:0x022a, B:833:0x0232, B:835:0x023a, B:836:0x0242, B:838:0x024a, B:839:0x0256, B:841:0x025e, B:842:0x0266, B:844:0x026e, B:845:0x027b, B:847:0x0283, B:848:0x028c, B:850:0x0294, B:851:0x029c, B:853:0x02a4, B:854:0x02ac, B:856:0x02b4, B:857:0x02c1, B:859:0x02c9, B:860:0x02d1, B:862:0x02d9, B:863:0x02e6, B:865:0x02ee, B:866:0x02f8, B:868:0x0300, B:869:0x030c, B:871:0x0314, B:872:0x031c, B:874:0x0324, B:875:0x0330, B:877:0x0338, B:878:0x0340, B:880:0x0348, B:881:0x0350, B:883:0x0358, B:884:0x0360, B:886:0x0368, B:887:0x0372, B:889:0x037a, B:890:0x0382, B:892:0x038a, B:893:0x0392, B:895:0x039a, B:896:0x03a2, B:898:0x03aa, B:899:0x03b2, B:901:0x03ba, B:902:0x03cb, B:904:0x03d3, B:905:0x03db, B:907:0x03e3, B:908:0x03eb, B:910:0x03f4, B:911:0x0400, B:913:0x0408, B:914:0x0410, B:916:0x0418, B:917:0x0420, B:919:0x0428, B:920:0x0430, B:922:0x0438, B:923:0x0440, B:925:0x0448, B:926:0x0454, B:928:0x045c, B:929:0x0468, B:931:0x0470, B:932:0x0478, B:934:0x0480, B:935:0x0488, B:937:0x0490, B:938:0x0498, B:940:0x04a0, B:941:0x04a8, B:943:0x04b0, B:944:0x04b8, B:946:0x04c0, B:947:0x04c8, B:949:0x04d0, B:950:0x04d8, B:952:0x04e0, B:953:0x04e8, B:955:0x04f0, B:956:0x04f8, B:958:0x0500, B:959:0x0508, B:961:0x0514, B:962:0x051c, B:964:0x0524, B:965:0x052c, B:967:0x0534, B:968:0x053c, B:970:0x0544, B:971:0x0550, B:973:0x0558, B:974:0x0560, B:976:0x0568, B:977:0x0570, B:979:0x0579, B:980:0x0581, B:982:0x0589, B:983:0x0593, B:985:0x059b, B:986:0x05a7, B:988:0x05af, B:989:0x05b7, B:991:0x05bf, B:992:0x05c7, B:994:0x05cf, B:995:0x05d7, B:997:0x05df, B:998:0x05f0, B:1000:0x05f8, B:1001:0x0600, B:1003:0x0609, B:1004:0x0611, B:1006:0x0619, B:1007:0x0621, B:1009:0x0629, B:1010:0x0635, B:1012:0x063d, B:1013:0x0645, B:1015:0x064d, B:1016:0x0655, B:1018:0x065d, B:1019:0x0665, B:1021:0x066d, B:1022:0x0675, B:1024:0x067d, B:1025:0x068a, B:1027:0x0692, B:1028:0x069e, B:1030:0x06a6, B:1031:0x06b2, B:1033:0x06ba, B:1034:0x06c6, B:1036:0x06ce, B:1037:0x06d6, B:1039:0x06de, B:1040:0x06eb, B:1042:0x06f3, B:1043:0x06fb, B:1045:0x0703, B:1046:0x070b, B:1048:0x0713, B:1049:0x071e, B:1051:0x0726, B:1052:0x0733, B:1054:0x073b, B:1055:0x0743, B:1057:0x074b, B:1058:0x0757, B:1060:0x075f, B:1061:0x0767, B:1063:0x076f, B:1064:0x0777, B:1066:0x077f, B:1067:0x0787, B:1069:0x078f, B:1070:0x0797, B:1072:0x079f, B:1073:0x07a7, B:1075:0x07af, B:1076:0x07b7, B:1078:0x07bf, B:1079:0x07c7, B:1081:0x07d3, B:1082:0x07e0, B:1084:0x07e8, B:1085:0x07f7, B:1087:0x07ff, B:1088:0x0807, B:1090:0x080f, B:1091:0x081b, B:1093:0x0823, B:1094:0x082f, B:1096:0x0837, B:1097:0x083f, B:1099:0x0847, B:1100:0x084f, B:1102:0x0857, B:1103:0x085f, B:1105:0x0867, B:1106:0x0874, B:1108:0x087c, B:1109:0x088d, B:1111:0x0895, B:1112:0x089d, B:1114:0x08a5, B:1115:0x08ad, B:1117:0x08b6, B:1118:0x08be, B:1120:0x08c6, B:1121:0x08ce, B:1123:0x08d6, B:1124:0x08de, B:1126:0x08e6, B:1127:0x08f3, B:1129:0x08fb, B:1130:0x0903, B:1132:0x090b, B:1133:0x0917, B:1135:0x091f, B:1136:0x0927, B:1138:0x092f, B:1139:0x0937, B:1141:0x0940, B:1142:0x0952, B:1144:0x095a, B:1145:0x0962, B:1147:0x096a, B:1148:0x0972, B:1150:0x097a, B:1151:0x0982, B:1153:0x098a, B:1154:0x0996, B:1156:0x099e, B:1157:0x09a6, B:1159:0x09ae, B:1160:0x09b6, B:1162:0x09be, B:1163:0x09c6, B:1165:0x09d2, B:1166:0x09da, B:1168:0x09e2, B:1169:0x09ea, B:1171:0x09f2, B:1172:0x09fa, B:1174:0x0a02, B:1175:0x0a0a, B:1177:0x0a12, B:1178:0x0a1e, B:1180:0x0a26, B:1181:0x0a37, B:1183:0x0a3f, B:1184:0x0a47, B:1186:0x0a4f, B:1187:0x0a57, B:1189:0x0a5f, B:1190:0x0a6b, B:1192:0x0a73, B:1193:0x0a7b, B:1195:0x0a83, B:1196:0x0a90, B:1198:0x0a98, B:1199:0x0aa0, B:1201:0x0aa8, B:1202:0x0ab0, B:1204:0x0ab8, B:1205:0x0ac4, B:1207:0x0acc, B:1208:0x0ad4, B:1210:0x0adc, B:1211:0x0ae8, B:1213:0x0af1, B:1214:0x0af9, B:1216:0x0b01, B:1217:0x0b09, B:1219:0x0b11, B:1220:0x0b19, B:1222:0x0b21, B:1223:0x0b29, B:1225:0x0b31, B:1226:0x0b39, B:1228:0x0b41, B:1229:0x0b52, B:1231:0x0b5a, B:1232:0x0b62, B:1234:0x0b6a, B:1235:0x0b72, B:1237:0x0b7a, B:1238:0x0b82, B:1240:0x0b8a, B:1241:0x0b92, B:1243:0x0b9a, B:1244:0x0ba2, B:1246:0x0baa, B:1247:0x0bb3, B:1249:0x0bbb, B:1250:0x0bc3, B:1252:0x0bcc, B:1253:0x0bd8, B:1255:0x0be0, B:1256:0x0be8, B:1258:0x0bf0, B:1259:0x0bf8, B:1261:0x0c00, B:1262:0x0c08, B:1264:0x0c10, B:1265:0x0c18, B:1267:0x0c20, B:1268:0x0c28, B:1270:0x0c30, B:1271:0x0c38, B:1273:0x0c40, B:1274:0x0c55, B:1276:0x0c5d, B:1277:0x0c69, B:1279:0x0c71, B:1280:0x0c82, B:1282:0x0c8a, B:1283:0x0c92, B:1285:0x0c9a, B:1286:0x0ca2, B:1288:0x0caa, B:1289:0x0cb2, B:1291:0x0cba, B:1292:0x0cc2, B:1294:0x0cca, B:1295:0x0cd3, B:1297:0x0cdb, B:1298:0x0ce5, B:1300:0x0ced, B:1301:0x0cf5, B:1303:0x0cfd, B:1304:0x0d09, B:1306:0x0d11, B:1307:0x0d19, B:1309:0x0d21, B:1310:0x0d29, B:1312:0x0d31, B:1313:0x0d39, B:1315:0x0d41, B:1316:0x0d49, B:1318:0x0d51, B:1319:0x0d59, B:1321:0x0d61, B:1322:0x0d69, B:1324:0x0d71, B:1325:0x0d79, B:1327:0x0d81, B:1328:0x0d89, B:1330:0x0d91, B:1331:0x0d9d, B:1333:0x0da6, B:1334:0x0db2, B:1336:0x0dba, B:1337:0x0dc2, B:1339:0x0dca, B:1340:0x0dd2, B:1342:0x0dda, B:1343:0x0de2, B:1345:0x0dea, B:1346:0x0df2, B:1348:0x0dfa, B:1349:0x0e02, B:1351:0x0e0a, B:1352:0x0e16, B:1354:0x0e1e, B:1355:0x0e26, B:1357:0x0e2e, B:1358:0x0e36, B:1360:0x0e3e, B:1361:0x0e46, B:1363:0x0e4e, B:1364:0x0e5a, B:1366:0x0e62, B:1367:0x0e6a, B:1369:0x0e72, B:1370:0x0e7a, B:1372:0x0e82, B:1373:0x0e8a, B:1375:0x0e92, B:1376:0x0e9a, B:1378:0x0ea2, B:1379:0x0eaa, B:1381:0x0eb2, B:1382:0x0eba, B:1384:0x0ec2, B:1385:0x0eca, B:1387:0x0ed2, B:1388:0x0eda, B:1390:0x0ee2, B:1391:0x0eea, B:1393:0x0ef2, B:1394:0x0efa, B:1396:0x0f02, B:1397:0x0f0a, B:1399:0x0f12, B:1400:0x0f1a, B:1402:0x0f22, B:1403:0x0f2a, B:1405:0x0f32, B:1406:0x0f3a, B:1408:0x0f42, B:1409:0x0f4a, B:1411:0x0f52, B:1412:0x0f5a, B:1414:0x0f62, B:1415:0x0f72, B:1417:0x0f7a, B:1418:0x0f82, B:1420:0x0f8a, B:1421:0x0f96, B:1423:0x0f9e, B:1424:0x0fa6, B:1426:0x0fae, B:1427:0x0fb6, B:1429:0x0fbe, B:1431:0x0fd2, B:1433:0x0fda, B:1434:0x0fe5, B:1436:0x0fed, B:1437:0x0ff5, B:1439:0x0ffd, B:1440:0x1008, B:1442:0x1010, B:1443:0x1018, B:1445:0x1020, B:1446:0x1028, B:1448:0x1030, B:737:0x001b), top: B:1454:0x0005 }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            String str;
            C54075Qnn c54075Qnn = new C54075Qnn();
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -2088029621:
                                if (!strA0q.equals("should_override_render_animate_mask_effects_as_static")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    c54075Qnn.A3Y = abstractC78133k5.A1S();
                                    break;
                                }
                            case -2059483480:
                                if (strA0q.equals("playlist_id")) {
                                    c54075Qnn.A1d = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -2052566462:
                                if (strA0q.equals("is_avatar_story_sticker_mode_enabled")) {
                                    c54075Qnn.A2C = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -2042105081:
                                if (strA0q.equals("initial_effects")) {
                                    c54075Qnn.A0H(AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEffect.class));
                                    break;
                                }
                                break;
                            case -2036844657:
                                if (strA0q.equals("ar_game_payload")) {
                                    c54075Qnn.A1H = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -2015390141:
                                if (strA0q.equals("captured_media")) {
                                    c54075Qnn.A0G(AbstractC39481nm.A01(abstractC78133k5, c4mv, ComposerMedia.class));
                                    break;
                                }
                                break;
                            case -2001065897:
                                if (strA0q.equals("allow_music_sticker_for3rd_party_app")) {
                                    TriState triState = (TriState) AbstractC39481nm.A03(abstractC78133k5, c4mv, TriState.class);
                                    c54075Qnn.A09 = triState;
                                    str = "allowMusicStickerFor3rdPartyApp";
                                    C2N6.A07(triState, "allowMusicStickerFor3rdPartyApp");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1995111224:
                                if (strA0q.equals("should_finish_call_site_after_posting")) {
                                    c54075Qnn.A3U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1991407759:
                                if (strA0q.equals("inspiration_navigation_button_type")) {
                                    c54075Qnn.A1B = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1981187702:
                                if (strA0q.equals("reshare_to_story_metadata")) {
                                    c54075Qnn.A0U = (ReshareToStoryMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, ReshareToStoryMetadata.class);
                                    break;
                                }
                                break;
                            case -1961047560:
                                if (strA0q.equals("is_photo_sticker_popup_menu_enabled")) {
                                    c54075Qnn.A2j = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1956180611:
                                if (strA0q.equals("feed_attachment_config")) {
                                    FeedAttachmentConfig feedAttachmentConfig = (FeedAttachmentConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, FeedAttachmentConfig.class);
                                    c54075Qnn.A0c = feedAttachmentConfig;
                                    str = "feedAttachmentConfig";
                                    C2N6.A07(feedAttachmentConfig, "feedAttachmentConfig");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1937323901:
                                if (strA0q.equals("artist_name")) {
                                    c54075Qnn.A1K = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1905698766:
                                if (strA0q.equals("is_magic_montage_enabled")) {
                                    c54075Qnn.A2W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1887496520:
                                if (strA0q.equals("is_pre_capture_step_enabled")) {
                                    c54075Qnn.A2n = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1880724011:
                                if (strA0q.equals("is_r_m_s_collage_enabled")) {
                                    c54075Qnn.A2q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1836779549:
                                if (strA0q.equals("should_disable_mentions_in_text_tool")) {
                                    c54075Qnn.A3H = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1832452793:
                                if (strA0q.equals("should_disable_text_prompt_in_stories_editor")) {
                                    c54075Qnn.A3O = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1765153793:
                                if (strA0q.equals("initial_music_asset_id")) {
                                    c54075Qnn.A1X = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1743221103:
                                if (strA0q.equals("reel_editor_session_id")) {
                                    c54075Qnn.A1i = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1733544084:
                                if (strA0q.equals("should_return_to_picker_from_home_base_when_discard")) {
                                    c54075Qnn.A3Z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1727587173:
                                if (strA0q.equals("is_precapture_vertical_toolbar_enabled")) {
                                    c54075Qnn.A2p = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1723731798:
                                if (strA0q.equals("is_r_m_s_use_case_enabled")) {
                                    c54075Qnn.A2r = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1718266541:
                                if (strA0q.equals("default_gesture_layout_visibility")) {
                                    c54075Qnn.A00 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -1715756219:
                                if (strA0q.equals("should_navigate_to_news_feed_after_share")) {
                                    c54075Qnn.A3X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1693074601:
                                if (strA0q.equals("is_stories_imagine_enabled")) {
                                    c54075Qnn.A2y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1651418066:
                                if (strA0q.equals("enable_new_effects_in_live")) {
                                    c54075Qnn.A25 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1650767232:
                                if (strA0q.equals("selected_affiliate_link_url")) {
                                    c54075Qnn.A1n = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1647298572:
                                if (strA0q.equals("inspiration_story_source_metadata")) {
                                    c54075Qnn.A0o = (InspirationStorySourceMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStorySourceMetadata.class);
                                    break;
                                }
                                break;
                            case -1636547810:
                                if (strA0q.equals("initial_backdrop_uri")) {
                                    c54075Qnn.A1U = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1635407973:
                                if (strA0q.equals("is_text_tool_mention_disabled")) {
                                    c54075Qnn.A33 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1626226103:
                                if (strA0q.equals("is_photo_import_enabled")) {
                                    c54075Qnn.A2h = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1623320691:
                                if (strA0q.equals("default_open_tray")) {
                                    c54075Qnn.A0H = (Pg7) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg7.class);
                                    break;
                                }
                                break;
                            case -1615862324:
                                if (strA0q.equals("is_auto_created_reel")) {
                                    c54075Qnn.A2B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1609370909:
                                if (strA0q.equals("is_attributed_music")) {
                                    c54075Qnn.A29 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1565435342:
                                if (strA0q.equals("should_show_hashtag_is_applied_prompt_in_camera")) {
                                    c54075Qnn.A3d = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1559386018:
                                if (strA0q.equals("is_moments")) {
                                    c54075Qnn.A2X = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1545463088:
                                if (strA0q.equals("is_from_homebase")) {
                                    c54075Qnn.A2L = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1487818092:
                                if (strA0q.equals("tall_screen_support_enabled_entry_point")) {
                                    c54075Qnn.A0h = (EnumC52193Pey) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52193Pey.class);
                                    break;
                                }
                                break;
                            case -1449840626:
                                if (strA0q.equals("should_uplevel_a_i_tool")) {
                                    c54075Qnn.A0L = (PeO) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeO.class);
                                    break;
                                }
                                break;
                            case -1446124444:
                                if (strA0q.equals("is_session_saver_disabled")) {
                                    c54075Qnn.A2w = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1428443576:
                                if (strA0q.equals("recommendation_media_hint")) {
                                    c54075Qnn.A1h = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1411534108:
                                if (strA0q.equals("should_show_playlist_is_applied_prompt_in_camera")) {
                                    c54075Qnn.A3i = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1406325327:
                                if (strA0q.equals("should_disable_ai_text_suggestions")) {
                                    c54075Qnn.A3B = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1393434894:
                                if (strA0q.equals("is_cross_platform_mention_sticker_enabled")) {
                                    c54075Qnn.A2G = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1355433341:
                                if (strA0q.equals("should_disable_music_stickers_for_photos")) {
                                    c54075Qnn.A3I = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1295698572:
                                if (strA0q.equals("should_create_reel_from_vod_fragment_after_timeline_editor")) {
                                    c54075Qnn.A3A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1263076693:
                                if (strA0q.equals("is_x_post_to_i_g_disabled")) {
                                    c54075Qnn.A37 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1258197829:
                                if (strA0q.equals("events_inspiration_configuration")) {
                                    c54075Qnn.A0D = (EventsInspirationConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, EventsInspirationConfiguration.class);
                                    break;
                                }
                                break;
                            case -1252204661:
                                if (strA0q.equals("is_from_notification")) {
                                    c54075Qnn.A2M = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1250074555:
                                if (strA0q.equals("inspiration_sprout_allow_list")) {
                                    c54075Qnn.A12 = AbstractC39481nm.A01(abstractC78133k5, c4mv, EnumC52209Pfy.class);
                                    break;
                                }
                                break;
                            case -1233601014:
                                if (strA0q.equals("required_style_categories")) {
                                    c54075Qnn.A0J(AbstractC50865Og0.A0X(abstractC78133k5, c4mv));
                                    break;
                                }
                                break;
                            case -1219127316:
                                if (strA0q.equals("default_effects_tray_category")) {
                                    c54075Qnn.A1Q = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1205820438:
                                if (strA0q.equals("are_avatar_stickers_disabled")) {
                                    c54075Qnn.A1w = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1191041620:
                                if (strA0q.equals("is_reels_gallery_multi_select_enabled")) {
                                    c54075Qnn.A2u = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1187973399:
                                if (strA0q.equals("notif_type")) {
                                    c54075Qnn.A1a = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1161012652:
                                if (strA0q.equals("editor_config")) {
                                    EditorConfig editorConfig = (EditorConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, EditorConfig.class);
                                    c54075Qnn.A0a = editorConfig;
                                    str = "editorConfig";
                                    C2N6.A07(editorConfig, "editorConfig");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -1149043378:
                                if (strA0q.equals("inspiration_ar_ads_configuration")) {
                                    c54075Qnn.A0e = (InspirationArAdsConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationArAdsConfiguration.class);
                                    break;
                                }
                                break;
                            case -1134900197:
                                if (strA0q.equals("previously_selected_media")) {
                                    ImmutableMap immutableMapA0Z = AbstractC50866Og1.A0Z(abstractC78133k5, c4mv, C38151ky.A03(String.class), Integer.class);
                                    c54075Qnn.A18 = immutableMapA0Z;
                                    C2N6.A07(immutableMapA0Z, "previouslySelectedMedia");
                                    break;
                                }
                                break;
                            case -1132860507:
                                if (strA0q.equals("min_extra_duration_ms_for_trimming_eligibility")) {
                                    c54075Qnn.A07 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case -1128659975:
                                if (strA0q.equals("is_landscape_orientation_enabled")) {
                                    c54075Qnn.A2T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1125252810:
                                if (strA0q.equals("music_sticker_style_override")) {
                                    c54075Qnn.A1C = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case -1103688630:
                                if (strA0q.equals("is_ueg_caption_button_enabled")) {
                                    c54075Qnn.A35 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1062312915:
                                if (strA0q.equals("should_disable_i_g_offending_stickers_warning")) {
                                    c54075Qnn.A3G = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -1057593495:
                                if (strA0q.equals("suggested_song_id")) {
                                    c54075Qnn.A1o = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -1053815434:
                                if (strA0q.equals("then_and_now_model")) {
                                    c54075Qnn.A0t = (InspirationThenAndNowModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationThenAndNowModel.class);
                                    break;
                                }
                                break;
                            case -986486022:
                                if (strA0q.equals("should_disable_share_sheet_reset_on_resume")) {
                                    c54075Qnn.A3L = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -964224408:
                                if (strA0q.equals("initial_composer_session_id")) {
                                    c54075Qnn.A0L(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case -959482019:
                                if (strA0q.equals("should_launch_vod_composer_after_timeline_editor")) {
                                    c54075Qnn.A3V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -934675455:
                                if (strA0q.equals("is_from_feed_composer")) {
                                    c54075Qnn.A2K = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -923338906:
                                if (strA0q.equals("is_music_first_sound_sync_flow_enabled")) {
                                    c54075Qnn.A2b = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -909290296:
                                if (strA0q.equals("initial_imagine_prompt")) {
                                    c54075Qnn.A1W = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -902603187:
                                if (strA0q.equals("is_immersive_reels_reshare")) {
                                    c54075Qnn.A2R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -897916220:
                                if (strA0q.equals("open_sound_sync_action_type")) {
                                    PeR peR = (PeR) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeR.class);
                                    c54075Qnn.A0V = peR;
                                    str = "openSoundSyncActionType";
                                    C2N6.A07(peR, "openSoundSyncActionType");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -880770814:
                                if (strA0q.equals("is_post_level_music_enabled")) {
                                    c54075Qnn.A2l = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -847701647:
                                if (strA0q.equals("preselected_share_to_channel_thread_id")) {
                                    c54075Qnn.A1f = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -835968619:
                                if (strA0q.equals("ar_game_camera_type")) {
                                    c54075Qnn.A1F = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -816638833:
                                if (strA0q.equals("ar_game_i_d")) {
                                    c54075Qnn.A1G = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -809683138:
                                if (strA0q.equals("vpv_id")) {
                                    c54075Qnn.A1t = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -807906463:
                                if (strA0q.equals("ig_downstream_xpost_meta_data")) {
                                    c54075Qnn.A0C = (CxpDownstreamUseXpostMetadata) AbstractC39481nm.A03(abstractC78133k5, c4mv, CxpDownstreamUseXpostMetadata.class);
                                    break;
                                }
                                break;
                            case -785253473:
                                if (strA0q.equals("camera_button_tooltip_description_text")) {
                                    c54075Qnn.A1L = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -784855684:
                                if (strA0q.equals("ready_made_suggestion_model")) {
                                    c54075Qnn.A0A = (SuggestionModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, SuggestionModel.class);
                                    break;
                                }
                                break;
                            case -708101509:
                                if (strA0q.equals("is_pre_capture_bug_reporting_enabled")) {
                                    c54075Qnn.A2m = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -699258711:
                                if (strA0q.equals("is_music_tool_enabled")) {
                                    c54075Qnn.A2e = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -679501158:
                                if (strA0q.equals("initial_form_type")) {
                                    c54075Qnn.A08((EnumC52187Pes) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52187Pes.class));
                                    break;
                                }
                                break;
                            case -678166542:
                                if (strA0q.equals("enable_camera_movable_overlays")) {
                                    c54075Qnn.A24 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -672891499:
                                if (strA0q.equals("inspiration_perf_configuration")) {
                                    c54075Qnn.A0l = (InspirationPerfConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPerfConfiguration.class);
                                    break;
                                }
                                break;
                            case -654502307:
                                if (strA0q.equals("is_suggestion_sticker_tray_disabled")) {
                                    c54075Qnn.A31 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -636436083:
                                if (strA0q.equals("disable_canvas_letterboxing")) {
                                    c54075Qnn.A21 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -624001906:
                                if (strA0q.equals("publishing_config")) {
                                    PublishingConfig publishingConfig = (PublishingConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, PublishingConfig.class);
                                    c54075Qnn.A0q = publishingConfig;
                                    str = "publishingConfig";
                                    C2N6.A07(publishingConfig, "publishingConfig");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -602118432:
                                if (strA0q.equals("goodwill_inspiration_composer_logging_params")) {
                                    c54075Qnn.A0E = (GoodwillInspirationComposerLoggingParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, GoodwillInspirationComposerLoggingParams.class);
                                    break;
                                }
                                break;
                            case -590080183:
                                if (strA0q.equals("allows_box_crop_mode")) {
                                    c54075Qnn.A1v = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -553148358:
                                if (strA0q.equals("selected_affiliate_link_product_id")) {
                                    c54075Qnn.A1l = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -548385864:
                                if (strA0q.equals("is_reaction_reels")) {
                                    c54075Qnn.A2s = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -539238044:
                                if (strA0q.equals(AbstractC22351AkC.A00(28))) {
                                    c54075Qnn.A1k = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -536851384:
                                if (strA0q.equals("should_select_newsfeed")) {
                                    c54075Qnn.A3a = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -518931170:
                                if (strA0q.equals("ar_game_promise_id")) {
                                    c54075Qnn.A1I = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -517642226:
                                if (strA0q.equals("should_share_to_story_only")) {
                                    c54075Qnn.A3c = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -500533791:
                                if (strA0q.equals("initial_text_for_structured_composer")) {
                                    c54075Qnn.A0G = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                                break;
                            case -479954332:
                                if (strA0q.equals("should_enable_camera_settings_button")) {
                                    c54075Qnn.A3R = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -470742285:
                                if (strA0q.equals("progress_bar_style")) {
                                    c54075Qnn.A03 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -455972994:
                                if (strA0q.equals("is_stories_recap")) {
                                    c54075Qnn.A2z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -454117942:
                                if (strA0q.equals("tracking_config")) {
                                    TrackingConfig trackingConfig = (TrackingConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, TrackingConfig.class);
                                    c54075Qnn.A0r = trackingConfig;
                                    str = "trackingConfig";
                                    C2N6.A07(trackingConfig, "trackingConfig");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -384449927:
                                if (strA0q.equals("should_show_music_digest_sections")) {
                                    c54075Qnn.A3f = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -378983436:
                                if (strA0q.equals("should_disable_swap_photo_on_discard")) {
                                    c54075Qnn.A3N = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -375084143:
                                if (strA0q.equals("inspiration_camera_configuration")) {
                                    c54075Qnn.A0f = (InspirationCameraConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationCameraConfiguration.class);
                                    break;
                                }
                                break;
                            case -348406620:
                                if (strA0q.equals("should_enable_reconcile_overlays")) {
                                    c54075Qnn.A3S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -345699824:
                                if (strA0q.equals("camera_post_context_source")) {
                                    String strA04 = AbstractC39481nm.A04(abstractC78133k5);
                                    c54075Qnn.A1M = strA04;
                                    C2N6.A07(strA04, "cameraPostContextSource");
                                    break;
                                }
                                break;
                            case -331746686:
                                if (strA0q.equals("is_multimedia_enabled")) {
                                    c54075Qnn.A2Z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -318272732:
                                if (strA0q.equals("is_text_enabled")) {
                                    c54075Qnn.A32 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -282628298:
                                if (strA0q.equals("was_delayed_to_fetch_consent_state")) {
                                    c54075Qnn.A3o = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -268454720:
                                if (strA0q.equals("challenge_prompt")) {
                                    c54075Qnn.A1P = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case -144932733:
                                if (strA0q.equals("should_disable_effect_switching")) {
                                    c54075Qnn.A3E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -129910835:
                                if (strA0q.equals("navigation_config")) {
                                    NavigationConfig navigationConfig = (NavigationConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, NavigationConfig.class);
                                    c54075Qnn.A0p = navigationConfig;
                                    str = "navigationConfig";
                                    C2N6.A07(navigationConfig, "navigationConfig");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case -123808072:
                                if (strA0q.equals("default_open_tray_in_post_capture_when_other_trays_are_dismissed")) {
                                    c54075Qnn.A07((Pg7) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pg7.class));
                                    break;
                                }
                                break;
                            case -86802628:
                                if (strA0q.equals("is_from_story_viewer")) {
                                    c54075Qnn.A2O = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -80173038:
                                if (strA0q.equals("should_add_preset_overlays_in_photo_collage")) {
                                    c54075Qnn.A38 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -64636662:
                                if (strA0q.equals("should_use_birthday_spark_layout")) {
                                    c54075Qnn.A3k = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -62422765:
                                if (strA0q.equals("facecast_configuration")) {
                                    c54075Qnn.A0X = (FacecastConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, FacecastConfiguration.class);
                                    break;
                                }
                                break;
                            case -59551800:
                                if (strA0q.equals("platform_camera_share_configuration")) {
                                    c54075Qnn.A0u = (PlatformCameraShareConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, PlatformCameraShareConfiguration.class);
                                    break;
                                }
                                break;
                            case -49470743:
                                if (strA0q.equals("should_add_preset_stickers_when_existing_stickers_are_present")) {
                                    c54075Qnn.A39 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -36051548:
                                if (strA0q.equals("pre_applied_effects")) {
                                    ImmutableList immutableListA01 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationEffect.class);
                                    c54075Qnn.A15 = immutableListA01;
                                    C2N6.A07(immutableListA01, "preAppliedEffects");
                                    break;
                                }
                                break;
                            case -25593663:
                                if (strA0q.equals(C18M.A00(56))) {
                                    c54075Qnn.A0E((InspirationStartReason) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationStartReason.class));
                                    break;
                                }
                                break;
                            case 1118881:
                                if (strA0q.equals("should_disable_stories_drafts")) {
                                    c54075Qnn.A3M = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 32914938:
                                if (strA0q.equals("is_capture_only")) {
                                    c54075Qnn.A2E = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 38090285:
                                if (strA0q.equals("should_disable_music_stickers_for_suggestions")) {
                                    c54075Qnn.A3J = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 40696373:
                                if (strA0q.equals("is_photo_preview_disabled")) {
                                    c54075Qnn.A2i = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 68250316:
                                if (strA0q.equals("is_from_camera_capture")) {
                                    c54075Qnn.A2J = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 81039660:
                                if (strA0q.equals("force_show_no_edit_nux")) {
                                    c54075Qnn.A26 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 96858564:
                                if (strA0q.equals("is_camera_roll_enabled")) {
                                    c54075Qnn.A2D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 100376876:
                                if (strA0q.equals("suggestion_component_model")) {
                                    c54075Qnn.A0S = (SuggestionComponentModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, SuggestionComponentModel.class);
                                    break;
                                }
                                break;
                            case 112359031:
                                if (strA0q.equals("challenge_id")) {
                                    c54075Qnn.A1O = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 129543048:
                                if (strA0q.equals("instagram_cross_posting_state")) {
                                    c54075Qnn.A0D((PeA) AbstractC39481nm.A03(abstractC78133k5, c4mv, PeA.class));
                                    break;
                                }
                                break;
                            case 132905395:
                                if (strA0q.equals("inspiration_form_types")) {
                                    c54075Qnn.A0I(AbstractC39481nm.A01(abstractC78133k5, c4mv, EnumC52187Pes.class));
                                    break;
                                }
                                break;
                            case 197061157:
                                if (strA0q.equals("is_auto_attributed_licensed_music")) {
                                    c54075Qnn.A2A = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 203591619:
                                if (strA0q.equals("is_launched_from_camera_shortcut")) {
                                    c54075Qnn.A2U = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 255015490:
                                if (strA0q.equals("starting_mode")) {
                                    c54075Qnn.A0F((EnumC52178Pei) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52178Pei.class));
                                    break;
                                }
                                break;
                            case 262029785:
                                if (strA0q.equals("is_multi_capture_timeline_editor_enabled")) {
                                    c54075Qnn.A2Y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 262094888:
                                if (strA0q.equals("close_camera_transition")) {
                                    c54075Qnn.A0Y = (Pe8) AbstractC39481nm.A03(abstractC78133k5, c4mv, Pe8.class);
                                    break;
                                }
                                break;
                            case 262798576:
                                if (strA0q.equals("download_remote_media_in_u_e_g_model")) {
                                    c54075Qnn.A0M = (DownloadRemoteMediaInUEGModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, DownloadRemoteMediaInUEGModel.class);
                                    break;
                                }
                                break;
                            case 263344827:
                                if (strA0q.equals("initial_remix_data")) {
                                    c54075Qnn.A0J = (InspirationRemixData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationRemixData.class);
                                    break;
                                }
                                break;
                            case 273590496:
                                if (strA0q.equals("inspiration_post_action")) {
                                    c54075Qnn.A0A((InspirationPostAction) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationPostAction.class));
                                    break;
                                }
                                break;
                            case 318942489:
                                if (strA0q.equals("max_video_duration_ms_override")) {
                                    c54075Qnn.A1D = ECK.A19(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 335461072:
                                if (strA0q.equals("is_music_sticker_enabled")) {
                                    c54075Qnn.A2c = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 390435437:
                                if (strA0q.equals("is_sticker_prefetch_disabled")) {
                                    c54075Qnn.A2x = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 410708767:
                                if (strA0q.equals("is_green_screen_enabled")) {
                                    c54075Qnn.A2P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 459465032:
                                if (strA0q.equals("initial_text_for_text_tool_params")) {
                                    c54075Qnn.A0T = (InspirationInitialTextToolTextParams) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationInitialTextToolTextParams.class);
                                    break;
                                }
                                break;
                            case 468633549:
                                if (strA0q.equals("reasons_failed")) {
                                    c54075Qnn.A1g = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 554889940:
                                if (strA0q.equals("target_audio_library_product")) {
                                    c54075Qnn.A1p = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 563435503:
                                if (strA0q.equals("is_effects_enabled")) {
                                    c54075Qnn.A2H = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 566008449:
                                if (strA0q.equals("entry_surface_config")) {
                                    EntrySurfaceConfig entrySurfaceConfig = (EntrySurfaceConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, EntrySurfaceConfig.class);
                                    c54075Qnn.A0b = entrySurfaceConfig;
                                    str = "entrySurfaceConfig";
                                    C2N6.A07(entrySurfaceConfig, "entrySurfaceConfig");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 571184389:
                                if (strA0q.equals("selected_media_item_index")) {
                                    c54075Qnn.A04 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 574519571:
                                if (strA0q.equals("artist_id")) {
                                    c54075Qnn.A1J = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 603472080:
                                if (strA0q.equals("disable_virtual_video_player")) {
                                    c54075Qnn.A23 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 604168392:
                                if (strA0q.equals("nux_configuration")) {
                                    c54075Qnn.A0k = (InspirationNUXConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationNUXConfiguration.class);
                                    break;
                                }
                                break;
                            case 616452088:
                                if (strA0q.equals("initial_additional_remixable_video_asset_meta_data")) {
                                    c54075Qnn.A0y = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationRemixableVideoAssetMetaData.class);
                                    break;
                                }
                                break;
                            case 618308631:
                                if (strA0q.equals("target_linked_video_id")) {
                                    c54075Qnn.A1q = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 622279865:
                                if (strA0q.equals("is_lazy_sticker_styles_loading_enabled")) {
                                    c54075Qnn.A2V = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 629051211:
                                if (strA0q.equals("min_capture_duration_ms")) {
                                    c54075Qnn.A06 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 678319539:
                                if (strA0q.equals("inspiration_video_template")) {
                                    c54075Qnn.A0R = (InspirationVideoTemplate) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoTemplate.class);
                                    break;
                                }
                                break;
                            case 708948710:
                                if (strA0q.equals("should_display_camera_roll_effect_tooltip")) {
                                    c54075Qnn.A3P = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 783180635:
                                if (strA0q.equals("should_disable_reels_drafts")) {
                                    c54075Qnn.A3K = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 786700730:
                                if (strA0q.equals(AbstractC44809L6o.A00(126))) {
                                    c54075Qnn.A01 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 806329176:
                                if (strA0q.equals("photos_to_reels_originating_media_id")) {
                                    c54075Qnn.A1b = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 816448728:
                                if (strA0q.equals("playlist_name")) {
                                    c54075Qnn.A1e = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 935086589:
                                if (strA0q.equals("is_try_meta_ai_imagine_sticker_disabled")) {
                                    c54075Qnn.A34 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 973249636:
                                if (strA0q.equals("should_show_only_preselected_effects")) {
                                    c54075Qnn.A3h = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1000522218:
                                if (strA0q.equals("selected_affiliate_link_product_name")) {
                                    c54075Qnn.A1m = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1002005952:
                                if (strA0q.equals("is_pre_capture_video_speed_tool_enabled")) {
                                    c54075Qnn.A2o = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1028618290:
                                if (strA0q.equals("disable_s_s_i_m_calculation")) {
                                    c54075Qnn.A22 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1052876074:
                                if (strA0q.equals("should_show_music_survey")) {
                                    c54075Qnn.A3g = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1060619483:
                                if (strA0q.equals("is_from_reels_draft")) {
                                    c54075Qnn.A2N = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1069403779:
                                if (strA0q.equals("should_disable_camera_roll_settings_button")) {
                                    c54075Qnn.A3C = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1072120879:
                                if (strA0q.equals("inspiration_multi_capture_reshoot_configuration")) {
                                    c54075Qnn.A0j = (InspirationMultiCaptureReshootConfiguration) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMultiCaptureReshootConfiguration.class);
                                    break;
                                }
                                break;
                            case 1079375640:
                                if (strA0q.equals("draft_tracking_info")) {
                                    c54075Qnn.A0i = (InspirationDraftTrackingInfo) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationDraftTrackingInfo.class);
                                    break;
                                }
                                break;
                            case 1125044929:
                                if (strA0q.equals("messaging_entry_point_data")) {
                                    c54075Qnn.A1Y = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1138506662:
                                if (strA0q.equals("is_inline_effects_tray_enabled")) {
                                    c54075Qnn.A2S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1145558980:
                                if (strA0q.equals("should_use_full_canvas")) {
                                    c54075Qnn.A3l = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1185038364:
                                if (strA0q.equals("is_green_screen_enabled_for_mimicry")) {
                                    c54075Qnn.A2Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1187116557:
                                if (strA0q.equals("try_it_surface_context")) {
                                    c54075Qnn.A0B = (TryItSurfaceContext) AbstractC39481nm.A03(abstractC78133k5, c4mv, TryItSurfaceContext.class);
                                    break;
                                }
                                break;
                            case 1242564424:
                                if (strA0q.equals("is_story_menu_button_disabled")) {
                                    c54075Qnn.A30 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1256895334:
                                if (strA0q.equals("is_photo_collage_option_enabled_only")) {
                                    c54075Qnn.A2g = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1313040735:
                                if (strA0q.equals("display_config")) {
                                    DisplayConfig displayConfig = (DisplayConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, DisplayConfig.class);
                                    c54075Qnn.A0Z = displayConfig;
                                    str = "displayConfig";
                                    C2N6.A07(displayConfig, "displayConfig");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1330115454:
                                if (strA0q.equals("hide_reels_branding")) {
                                    c54075Qnn.A27 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1355899748:
                                if (strA0q.equals("max_trimming_duration_ms")) {
                                    c54075Qnn.A05 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1364608805:
                                if (strA0q.equals("is_ar_game_effect")) {
                                    c54075Qnn.A28 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1401540487:
                                if (strA0q.equals("are_programmatic_stickers_disabled")) {
                                    c54075Qnn.A1y = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1429259214:
                                if (strA0q.equals("remote_auto_created_reel_media_items")) {
                                    c54075Qnn.A16 = AbstractC39481nm.A01(abstractC78133k5, c4mv, RemoteAutoCreatedReelMediaItem.class);
                                    break;
                                }
                                break;
                            case 1444149022:
                                if (strA0q.equals("hashtag_name")) {
                                    c54075Qnn.A1T = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1480358956:
                                if (strA0q.equals("is_effects_unification_camera_layout_in_shorts_enabled")) {
                                    c54075Qnn.A2I = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1486108624:
                                if (strA0q.equals("is_virtual_video_player_enabled")) {
                                    c54075Qnn.A36 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1532414354:
                                if (strA0q.equals("initial_text_for_share_sheet")) {
                                    c54075Qnn.A0F = (GraphQLTextWithEntities) AbstractC39481nm.A03(abstractC78133k5, c4mv, GraphQLTextWithEntities.class);
                                    break;
                                }
                                break;
                            case 1553646249:
                                if (strA0q.equals("midcard_ranking_tracking_string")) {
                                    c54075Qnn.A1Z = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1567043303:
                                if (strA0q.equals("birthday_model")) {
                                    c54075Qnn.A0s = (InspirationBirthdayModel) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationBirthdayModel.class);
                                    break;
                                }
                                break;
                            case 1570783455:
                                if (strA0q.equals("inspiration_template_suggestions")) {
                                    c54075Qnn.A13 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationVideoTemplate.class);
                                    break;
                                }
                                break;
                            case 1585335408:
                                if (strA0q.equals("initial_format_mode")) {
                                    c54075Qnn.A09((PhY) AbstractC39481nm.A03(abstractC78133k5, c4mv, PhY.class));
                                    break;
                                }
                                break;
                            case 1585914088:
                                if (strA0q.equals("should_skip_media_validation")) {
                                    c54075Qnn.A3j = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1592562286:
                                if (strA0q.equals("hashtag_id")) {
                                    String strA042 = AbstractC39481nm.A04(abstractC78133k5);
                                    c54075Qnn.A1S = strA042;
                                    C2N6.A07(strA042, "hashtagId");
                                    break;
                                }
                                break;
                            case 1597648742:
                                if (strA0q.equals("initial_music_start_time_ms")) {
                                    c54075Qnn.A02 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1607111254:
                                if (strA0q.equals("should_show_mini_preview")) {
                                    c54075Qnn.A3e = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1609298562:
                                if (strA0q.equals("entry_animation_type")) {
                                    c54075Qnn.A0K(AbstractC39481nm.A04(abstractC78133k5));
                                    break;
                                }
                                break;
                            case 1617292357:
                                if (strA0q.equals("initial_pre_capture_video_editing_data")) {
                                    c54075Qnn.A0B((InspirationVideoEditingData) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationVideoEditingData.class));
                                    break;
                                }
                                break;
                            case 1618134502:
                                if (strA0q.equals("is_music_enabled_on_saved_short_videos")) {
                                    c54075Qnn.A2a = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1623707901:
                                if (strA0q.equals("inspiration_multi_capture_state")) {
                                    c54075Qnn.A0O = (InspirationMultiCaptureState) AbstractC39481nm.A03(abstractC78133k5, c4mv, InspirationMultiCaptureState.class);
                                    break;
                                }
                                break;
                            case 1628772759:
                                if (strA0q.equals("is_music_tool_disabled_override")) {
                                    c54075Qnn.A2d = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1629108170:
                                if (strA0q.equals("should_enable_camera_roll_button")) {
                                    c54075Qnn.A3Q = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1629807414:
                                if (strA0q.equals("min_trimming_duration_ms")) {
                                    c54075Qnn.A08 = abstractC78133k5.A16();
                                    break;
                                }
                                break;
                            case 1677147945:
                                if (strA0q.equals("use_first_party_effects_only")) {
                                    c54075Qnn.A3n = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1678000832:
                                if (strA0q.equals("camera_roll_supported_types")) {
                                    FLB flb = (FLB) AbstractC39481nm.A03(abstractC78133k5, c4mv, FLB.class);
                                    c54075Qnn.A0v = flb;
                                    str = "cameraRollSupportedTypes";
                                    C2N6.A07(flb, "cameraRollSupportedTypes");
                                    C54075Qnn.A06(c54075Qnn, str);
                                    break;
                                }
                                abstractC78133k5.A2B();
                                break;
                            case 1705194411:
                                if (strA0q.equals("ueg_bottom_buttons_bar_header_message")) {
                                    c54075Qnn.A1r = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1719835999:
                                if (strA0q.equals("disable_auto_add_music_background")) {
                                    c54075Qnn.A20 = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1761275233:
                                if (strA0q.equals("temp_builder_value_extraction_only_bypass_validation_check")) {
                                    c54075Qnn.A3m = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1768996461:
                                if (strA0q.equals("vod_to_reels_composer_session_id")) {
                                    c54075Qnn.A1s = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 1824988769:
                                if (strA0q.equals("is_post_capture_effects_enabled")) {
                                    c54075Qnn.A2k = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1867916538:
                                if (strA0q.equals("should_log_composer_entry")) {
                                    c54075Qnn.A3W = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1868311601:
                                if (strA0q.equals("composer_source_screen")) {
                                    c54075Qnn.A0W = (EnumC52241Phl) AbstractC39481nm.A03(abstractC78133k5, c4mv, EnumC52241Phl.class);
                                    break;
                                }
                                break;
                            case 1871906596:
                                if (strA0q.equals("are_button_labels_clickable")) {
                                    c54075Qnn.A1x = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1892756557:
                                if (strA0q.equals("initial_music_asset_style")) {
                                    c54075Qnn.A1A = AbstractC50866Og1.A0l(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1931966366:
                                if (strA0q.equals("is_ready_made_suggested_stories")) {
                                    c54075Qnn.A2t = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1936376637:
                                if (strA0q.equals("should_disable_create_sticker")) {
                                    c54075Qnn.A3D = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1944424472:
                                if (strA0q.equals("is_non_cross_postable_i_g_stickers_disabled")) {
                                    c54075Qnn.A2f = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1949410892:
                                if (strA0q.equals("should_expand_music_pill")) {
                                    c54075Qnn.A3T = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1969000352:
                                if (strA0q.equals("inspiration_zoom_crop_gesture_auto_zoom_scale")) {
                                    c54075Qnn.A19 = AbstractC50866Og1.A0k(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 1980484797:
                                if (strA0q.equals("should_disable_giphy_stickers_for_photos")) {
                                    c54075Qnn.A3F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1986556410:
                                if (strA0q.equals("are_reaction_stickers_disabled")) {
                                    c54075Qnn.A1z = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1990162462:
                                if (strA0q.equals("is_reels_pre_capture_effects_system_enabled")) {
                                    c54075Qnn.A2v = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 1992960964:
                                if (strA0q.equals("should_set_activity_result_after_posting")) {
                                    c54075Qnn.A3b = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2012530081:
                                if (strA0q.equals("initial_movable_overlay_params")) {
                                    ImmutableList immutableListA012 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class);
                                    c54075Qnn.A10 = immutableListA012;
                                    C2N6.A07(immutableListA012, "initialMovableOverlayParams");
                                    break;
                                }
                                break;
                            case 2041903298:
                                if (strA0q.equals("initial_add_yours_template_overlay_params")) {
                                    ImmutableList immutableListA013 = AbstractC39481nm.A01(abstractC78133k5, c4mv, InspirationOverlayParamsHolder.class);
                                    c54075Qnn.A0x = immutableListA013;
                                    C2N6.A07(immutableListA013, "initialAddYoursTemplateOverlayParams");
                                    break;
                                }
                                break;
                            case 2044969671:
                                if (strA0q.equals("placeholder_text_gratitude")) {
                                    c54075Qnn.A1c = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2079714231:
                                if (strA0q.equals("aggregation_page_session_id")) {
                                    c54075Qnn.A1E = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2082252223:
                                if (strA0q.equals("new_releases_cluster_ids")) {
                                    c54075Qnn.A14 = AbstractC50865Og0.A0X(abstractC78133k5, c4mv);
                                    break;
                                }
                                break;
                            case 2083788458:
                                if (strA0q.equals("campaign_id")) {
                                    c54075Qnn.A1N = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                            case 2113218595:
                                if (strA0q.equals("initial_content_config")) {
                                    c54075Qnn.A0C((InitialContentConfig) AbstractC39481nm.A03(abstractC78133k5, c4mv, InitialContentConfig.class));
                                    break;
                                }
                                break;
                            case 2119569536:
                                if (strA0q.equals("is_collage_enabled")) {
                                    c54075Qnn.A2F = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case 2145097153:
                                if (strA0q.equals("reels_consumption_tracking")) {
                                    c54075Qnn.A1j = AbstractC39481nm.A04(abstractC78133k5);
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, InspirationConfiguration.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new InspirationConfiguration(c54075Qnn);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            InspirationConfiguration inspirationConfiguration = (InspirationConfiguration) obj;
            c4mk.A0m();
            AbstractC39481nm.A0E(c4mk, "aggregation_page_session_id", inspirationConfiguration.A1E);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.AYg(), "allow_music_sticker_for3rd_party_app");
            boolean z = inspirationConfiguration.A1v;
            c4mk.A16("allows_box_crop_mode");
            c4mk.A1D(z);
            AbstractC39481nm.A0E(c4mk, "ar_game_camera_type", inspirationConfiguration.A1F);
            AbstractC39481nm.A0E(c4mk, "ar_game_i_d", inspirationConfiguration.A1G);
            AbstractC39481nm.A0E(c4mk, "ar_game_payload", inspirationConfiguration.A1H);
            AbstractC39481nm.A0E(c4mk, "ar_game_promise_id", inspirationConfiguration.A1I);
            boolean z2 = inspirationConfiguration.A1w;
            c4mk.A16("are_avatar_stickers_disabled");
            c4mk.A1D(z2);
            boolean z3 = inspirationConfiguration.A1x;
            c4mk.A16("are_button_labels_clickable");
            c4mk.A1D(z3);
            boolean z4 = inspirationConfiguration.A1y;
            c4mk.A16("are_programmatic_stickers_disabled");
            c4mk.A1D(z4);
            boolean z5 = inspirationConfiguration.A1z;
            c4mk.A16("are_reaction_stickers_disabled");
            c4mk.A1D(z5);
            AbstractC39481nm.A0E(c4mk, "artist_id", inspirationConfiguration.A1J);
            AbstractC39481nm.A0E(c4mk, "artist_name", inspirationConfiguration.A1K);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0s, "birthday_model");
            AbstractC39481nm.A0E(c4mk, "camera_button_tooltip_description_text", inspirationConfiguration.A1L);
            AbstractC39481nm.A0E(c4mk, "camera_post_context_source", inspirationConfiguration.A1M);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.Adf(), "camera_roll_supported_types");
            AbstractC39481nm.A0E(c4mk, "campaign_id", inspirationConfiguration.A1N);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "captured_media", inspirationConfiguration.A0w);
            AbstractC39481nm.A0E(c4mk, "challenge_id", inspirationConfiguration.A1O);
            AbstractC39481nm.A0E(c4mk, "challenge_prompt", inspirationConfiguration.A1P);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0Y, "close_camera_transition");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0W, "composer_source_screen");
            AbstractC39481nm.A0E(c4mk, "default_effects_tray_category", inspirationConfiguration.A1Q);
            int i = inspirationConfiguration.A00;
            c4mk.A16("default_gesture_layout_visibility");
            c4mk.A0q(i);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0H, "default_open_tray");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.AjG(), "default_open_tray_in_post_capture_when_other_trays_are_dismissed");
            boolean z6 = inspirationConfiguration.A20;
            c4mk.A16("disable_auto_add_music_background");
            c4mk.A1D(z6);
            boolean z7 = inspirationConfiguration.A21;
            c4mk.A16("disable_canvas_letterboxing");
            c4mk.A1D(z7);
            boolean z8 = inspirationConfiguration.A22;
            c4mk.A16("disable_s_s_i_m_calculation");
            c4mk.A1D(z8);
            boolean z9 = inspirationConfiguration.A23;
            c4mk.A16("disable_virtual_video_player");
            c4mk.A1D(z9);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.AkB(), "display_config");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0M, "download_remote_media_in_u_e_g_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0i, "draft_tracking_info");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.Al4(), "editor_config");
            boolean z10 = inspirationConfiguration.A24;
            c4mk.A16("enable_camera_movable_overlays");
            c4mk.A1D(z10);
            boolean z11 = inspirationConfiguration.A25;
            c4mk.A16("enable_new_effects_in_live");
            c4mk.A1D(z11);
            AbstractC39481nm.A0E(c4mk, "entry_animation_type", inspirationConfiguration.A1R);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.AmW(), "entry_surface_config");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0D, "events_inspiration_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0X, "facecast_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.AoY(), "feed_attachment_config");
            boolean z12 = inspirationConfiguration.A26;
            c4mk.A16("force_show_no_edit_nux");
            c4mk.A1D(z12);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0E, "goodwill_inspiration_composer_logging_params");
            AbstractC39481nm.A0E(c4mk, "hashtag_id", inspirationConfiguration.A1S);
            AbstractC39481nm.A0E(c4mk, "hashtag_name", inspirationConfiguration.A1T);
            boolean z13 = inspirationConfiguration.A27;
            c4mk.A16("hide_reels_branding");
            c4mk.A1D(z13);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0C, "ig_downstream_xpost_meta_data");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "initial_add_yours_template_overlay_params", inspirationConfiguration.A0x);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "initial_additional_remixable_video_asset_meta_data", inspirationConfiguration.A0y);
            String strA00 = AbstractC44809L6o.A00(126);
            int i2 = inspirationConfiguration.A01;
            c4mk.A16(strA00);
            c4mk.A0q(i2);
            AbstractC39481nm.A0E(c4mk, "initial_backdrop_uri", inspirationConfiguration.A1U);
            AbstractC39481nm.A0E(c4mk, "initial_composer_session_id", inspirationConfiguration.A1V);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.Asz(), "initial_content_config");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "initial_effects", inspirationConfiguration.A0z);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.At0(), "initial_form_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.At1(), "initial_format_mode");
            AbstractC39481nm.A0E(c4mk, "initial_imagine_prompt", inspirationConfiguration.A1W);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "initial_movable_overlay_params", inspirationConfiguration.A10);
            AbstractC39481nm.A0E(c4mk, "initial_music_asset_id", inspirationConfiguration.A1X);
            AbstractC39481nm.A0C(c4mk, inspirationConfiguration.A1A, "initial_music_asset_style");
            int i3 = inspirationConfiguration.A02;
            c4mk.A16("initial_music_start_time_ms");
            c4mk.A0q(i3);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.At3(), "initial_pre_capture_video_editing_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0J, "initial_remix_data");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0F, "initial_text_for_share_sheet");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0G, "initial_text_for_structured_composer");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0T, "initial_text_for_text_tool_params");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0e, "inspiration_ar_ads_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0f, "inspiration_camera_configuration");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inspiration_form_types", inspirationConfiguration.AtY());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0j, "inspiration_multi_capture_reshoot_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0O, "inspiration_multi_capture_state");
            AbstractC39481nm.A0C(c4mk, inspirationConfiguration.A1B, "inspiration_navigation_button_type");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0l, "inspiration_perf_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.Atb(), "inspiration_post_action");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inspiration_sprout_allow_list", inspirationConfiguration.A12);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0o, "inspiration_story_source_metadata");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "inspiration_template_suggestions", inspirationConfiguration.A13);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0R, "inspiration_video_template");
            AbstractC39481nm.A0B(c4mk, inspirationConfiguration.A19, "inspiration_zoom_crop_gesture_auto_zoom_scale");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.Atj(), "instagram_cross_posting_state");
            boolean z14 = inspirationConfiguration.A28;
            c4mk.A16("is_ar_game_effect");
            c4mk.A1D(z14);
            boolean z15 = inspirationConfiguration.A29;
            c4mk.A16("is_attributed_music");
            c4mk.A1D(z15);
            boolean z16 = inspirationConfiguration.A2A;
            c4mk.A16("is_auto_attributed_licensed_music");
            c4mk.A1D(z16);
            boolean z17 = inspirationConfiguration.A2B;
            c4mk.A16("is_auto_created_reel");
            c4mk.A1D(z17);
            boolean z18 = inspirationConfiguration.A2C;
            c4mk.A16("is_avatar_story_sticker_mode_enabled");
            c4mk.A1D(z18);
            boolean z19 = inspirationConfiguration.A2D;
            c4mk.A16("is_camera_roll_enabled");
            c4mk.A1D(z19);
            boolean z20 = inspirationConfiguration.A2E;
            c4mk.A16("is_capture_only");
            c4mk.A1D(z20);
            boolean z21 = inspirationConfiguration.A2F;
            c4mk.A16("is_collage_enabled");
            c4mk.A1D(z21);
            boolean z22 = inspirationConfiguration.A2G;
            c4mk.A16("is_cross_platform_mention_sticker_enabled");
            c4mk.A1D(z22);
            boolean z23 = inspirationConfiguration.A2H;
            c4mk.A16("is_effects_enabled");
            c4mk.A1D(z23);
            boolean z24 = inspirationConfiguration.A2I;
            c4mk.A16("is_effects_unification_camera_layout_in_shorts_enabled");
            c4mk.A1D(z24);
            boolean z25 = inspirationConfiguration.A2J;
            c4mk.A16("is_from_camera_capture");
            c4mk.A1D(z25);
            boolean z26 = inspirationConfiguration.A2K;
            c4mk.A16("is_from_feed_composer");
            c4mk.A1D(z26);
            boolean z27 = inspirationConfiguration.A2L;
            c4mk.A16("is_from_homebase");
            c4mk.A1D(z27);
            boolean z28 = inspirationConfiguration.A2M;
            c4mk.A16("is_from_notification");
            c4mk.A1D(z28);
            boolean z29 = inspirationConfiguration.A2N;
            c4mk.A16("is_from_reels_draft");
            c4mk.A1D(z29);
            boolean z30 = inspirationConfiguration.A2O;
            c4mk.A16("is_from_story_viewer");
            c4mk.A1D(z30);
            boolean z31 = inspirationConfiguration.A2P;
            c4mk.A16("is_green_screen_enabled");
            c4mk.A1D(z31);
            boolean z32 = inspirationConfiguration.A2Q;
            c4mk.A16("is_green_screen_enabled_for_mimicry");
            c4mk.A1D(z32);
            boolean z33 = inspirationConfiguration.A2R;
            c4mk.A16("is_immersive_reels_reshare");
            c4mk.A1D(z33);
            boolean z34 = inspirationConfiguration.A2S;
            c4mk.A16("is_inline_effects_tray_enabled");
            c4mk.A1D(z34);
            boolean z35 = inspirationConfiguration.A2T;
            c4mk.A16("is_landscape_orientation_enabled");
            c4mk.A1D(z35);
            boolean z36 = inspirationConfiguration.A2U;
            c4mk.A16("is_launched_from_camera_shortcut");
            c4mk.A1D(z36);
            boolean z37 = inspirationConfiguration.A2V;
            c4mk.A16("is_lazy_sticker_styles_loading_enabled");
            c4mk.A1D(z37);
            boolean z38 = inspirationConfiguration.A2W;
            c4mk.A16("is_magic_montage_enabled");
            c4mk.A1D(z38);
            boolean z39 = inspirationConfiguration.A2X;
            c4mk.A16("is_moments");
            c4mk.A1D(z39);
            boolean z40 = inspirationConfiguration.A2Y;
            c4mk.A16("is_multi_capture_timeline_editor_enabled");
            c4mk.A1D(z40);
            boolean z41 = inspirationConfiguration.A2Z;
            c4mk.A16("is_multimedia_enabled");
            c4mk.A1D(z41);
            boolean z42 = inspirationConfiguration.A2a;
            c4mk.A16("is_music_enabled_on_saved_short_videos");
            c4mk.A1D(z42);
            boolean z43 = inspirationConfiguration.A2b;
            c4mk.A16("is_music_first_sound_sync_flow_enabled");
            c4mk.A1D(z43);
            boolean z44 = inspirationConfiguration.A2c;
            c4mk.A16("is_music_sticker_enabled");
            c4mk.A1D(z44);
            boolean z45 = inspirationConfiguration.A2d;
            c4mk.A16("is_music_tool_disabled_override");
            c4mk.A1D(z45);
            boolean z46 = inspirationConfiguration.A2e;
            c4mk.A16("is_music_tool_enabled");
            c4mk.A1D(z46);
            boolean z47 = inspirationConfiguration.A2f;
            c4mk.A16("is_non_cross_postable_i_g_stickers_disabled");
            c4mk.A1D(z47);
            boolean z48 = inspirationConfiguration.A2g;
            c4mk.A16("is_photo_collage_option_enabled_only");
            c4mk.A1D(z48);
            boolean z49 = inspirationConfiguration.A2h;
            c4mk.A16("is_photo_import_enabled");
            c4mk.A1D(z49);
            boolean z50 = inspirationConfiguration.A2i;
            c4mk.A16("is_photo_preview_disabled");
            c4mk.A1D(z50);
            boolean z51 = inspirationConfiguration.A2j;
            c4mk.A16("is_photo_sticker_popup_menu_enabled");
            c4mk.A1D(z51);
            boolean z52 = inspirationConfiguration.A2k;
            c4mk.A16("is_post_capture_effects_enabled");
            c4mk.A1D(z52);
            boolean z53 = inspirationConfiguration.A2l;
            c4mk.A16("is_post_level_music_enabled");
            c4mk.A1D(z53);
            boolean z54 = inspirationConfiguration.A2m;
            c4mk.A16("is_pre_capture_bug_reporting_enabled");
            c4mk.A1D(z54);
            boolean z55 = inspirationConfiguration.A2n;
            c4mk.A16("is_pre_capture_step_enabled");
            c4mk.A1D(z55);
            boolean z56 = inspirationConfiguration.A2o;
            c4mk.A16("is_pre_capture_video_speed_tool_enabled");
            c4mk.A1D(z56);
            boolean z57 = inspirationConfiguration.A2p;
            c4mk.A16("is_precapture_vertical_toolbar_enabled");
            c4mk.A1D(z57);
            boolean z58 = inspirationConfiguration.A2q;
            c4mk.A16("is_r_m_s_collage_enabled");
            c4mk.A1D(z58);
            boolean z59 = inspirationConfiguration.A2r;
            c4mk.A16("is_r_m_s_use_case_enabled");
            c4mk.A1D(z59);
            boolean z60 = inspirationConfiguration.A2s;
            c4mk.A16("is_reaction_reels");
            c4mk.A1D(z60);
            boolean z61 = inspirationConfiguration.A2t;
            c4mk.A16("is_ready_made_suggested_stories");
            c4mk.A1D(z61);
            boolean z62 = inspirationConfiguration.A2u;
            c4mk.A16("is_reels_gallery_multi_select_enabled");
            c4mk.A1D(z62);
            boolean z63 = inspirationConfiguration.A2v;
            c4mk.A16("is_reels_pre_capture_effects_system_enabled");
            c4mk.A1D(z63);
            boolean z64 = inspirationConfiguration.A2w;
            c4mk.A16("is_session_saver_disabled");
            c4mk.A1D(z64);
            boolean z65 = inspirationConfiguration.A2x;
            c4mk.A16("is_sticker_prefetch_disabled");
            c4mk.A1D(z65);
            boolean z66 = inspirationConfiguration.A2y;
            c4mk.A16("is_stories_imagine_enabled");
            c4mk.A1D(z66);
            boolean z67 = inspirationConfiguration.A2z;
            c4mk.A16("is_stories_recap");
            c4mk.A1D(z67);
            boolean z68 = inspirationConfiguration.A30;
            c4mk.A16("is_story_menu_button_disabled");
            c4mk.A1D(z68);
            boolean z69 = inspirationConfiguration.A31;
            c4mk.A16("is_suggestion_sticker_tray_disabled");
            c4mk.A1D(z69);
            boolean z70 = inspirationConfiguration.A32;
            c4mk.A16("is_text_enabled");
            c4mk.A1D(z70);
            boolean z71 = inspirationConfiguration.A33;
            c4mk.A16("is_text_tool_mention_disabled");
            c4mk.A1D(z71);
            boolean z72 = inspirationConfiguration.A34;
            c4mk.A16("is_try_meta_ai_imagine_sticker_disabled");
            c4mk.A1D(z72);
            boolean z73 = inspirationConfiguration.A35;
            c4mk.A16("is_ueg_caption_button_enabled");
            c4mk.A1D(z73);
            boolean z74 = inspirationConfiguration.A36;
            c4mk.A16("is_virtual_video_player_enabled");
            c4mk.A1D(z74);
            boolean z75 = inspirationConfiguration.A37;
            c4mk.A16("is_x_post_to_i_g_disabled");
            c4mk.A1D(z75);
            long j = inspirationConfiguration.A05;
            c4mk.A16("max_trimming_duration_ms");
            c4mk.A0u(j);
            AbstractC39481nm.A0D(c4mk, inspirationConfiguration.A1D, "max_video_duration_ms_override");
            AbstractC39481nm.A0E(c4mk, "messaging_entry_point_data", inspirationConfiguration.A1Y);
            AbstractC39481nm.A0E(c4mk, "midcard_ranking_tracking_string", inspirationConfiguration.A1Z);
            long j2 = inspirationConfiguration.A06;
            c4mk.A16("min_capture_duration_ms");
            c4mk.A0u(j2);
            long j3 = inspirationConfiguration.A07;
            c4mk.A16("min_extra_duration_ms_for_trimming_eligibility");
            c4mk.A0u(j3);
            long j4 = inspirationConfiguration.A08;
            c4mk.A16("min_trimming_duration_ms");
            c4mk.A0u(j4);
            AbstractC39481nm.A0C(c4mk, inspirationConfiguration.A1C, "music_sticker_style_override");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.B1a(), "navigation_config");
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "new_releases_cluster_ids", inspirationConfiguration.A14);
            AbstractC39481nm.A0E(c4mk, "notif_type", inspirationConfiguration.A1a);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0k, "nux_configuration");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.B3M(), "open_sound_sync_action_type");
            AbstractC39481nm.A0E(c4mk, "photos_to_reels_originating_media_id", inspirationConfiguration.A1b);
            AbstractC39481nm.A0E(c4mk, "placeholder_text_gratitude", inspirationConfiguration.A1c);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0u, "platform_camera_share_configuration");
            AbstractC39481nm.A0E(c4mk, "playlist_id", inspirationConfiguration.A1d);
            AbstractC39481nm.A0E(c4mk, "playlist_name", inspirationConfiguration.A1e);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "pre_applied_effects", inspirationConfiguration.A15);
            AbstractC39481nm.A0E(c4mk, "preselected_share_to_channel_thread_id", inspirationConfiguration.A1f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A18, "previously_selected_media");
            int i4 = inspirationConfiguration.A03;
            c4mk.A16("progress_bar_style");
            c4mk.A0q(i4);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.B8A(), "publishing_config");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0A, "ready_made_suggestion_model");
            AbstractC39481nm.A0E(c4mk, "reasons_failed", inspirationConfiguration.A1g);
            AbstractC39481nm.A0E(c4mk, "recommendation_media_hint", inspirationConfiguration.A1h);
            AbstractC39481nm.A0E(c4mk, "reel_editor_session_id", inspirationConfiguration.A1i);
            AbstractC39481nm.A0E(c4mk, "reels_consumption_tracking", inspirationConfiguration.A1j);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "remote_auto_created_reel_media_items", inspirationConfiguration.A16);
            AbstractC39481nm.A07(c4mk, abstractC90784Lo, "required_style_categories", inspirationConfiguration.BAd());
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0U, "reshare_to_story_metadata");
            AbstractC39481nm.A0E(c4mk, AbstractC22351AkC.A00(28), inspirationConfiguration.A1k);
            AbstractC39481nm.A0E(c4mk, "selected_affiliate_link_product_id", inspirationConfiguration.A1l);
            AbstractC39481nm.A0E(c4mk, "selected_affiliate_link_product_name", inspirationConfiguration.A1m);
            AbstractC39481nm.A0E(c4mk, "selected_affiliate_link_url", inspirationConfiguration.A1n);
            int i5 = inspirationConfiguration.A04;
            c4mk.A16("selected_media_item_index");
            c4mk.A0q(i5);
            boolean z76 = inspirationConfiguration.A38;
            c4mk.A16("should_add_preset_overlays_in_photo_collage");
            c4mk.A1D(z76);
            boolean z77 = inspirationConfiguration.A39;
            c4mk.A16("should_add_preset_stickers_when_existing_stickers_are_present");
            c4mk.A1D(z77);
            boolean z78 = inspirationConfiguration.A3A;
            c4mk.A16("should_create_reel_from_vod_fragment_after_timeline_editor");
            c4mk.A1D(z78);
            boolean z79 = inspirationConfiguration.A3B;
            c4mk.A16("should_disable_ai_text_suggestions");
            c4mk.A1D(z79);
            boolean z80 = inspirationConfiguration.A3C;
            c4mk.A16("should_disable_camera_roll_settings_button");
            c4mk.A1D(z80);
            boolean z81 = inspirationConfiguration.A3D;
            c4mk.A16("should_disable_create_sticker");
            c4mk.A1D(z81);
            boolean z82 = inspirationConfiguration.A3E;
            c4mk.A16("should_disable_effect_switching");
            c4mk.A1D(z82);
            boolean z83 = inspirationConfiguration.A3F;
            c4mk.A16("should_disable_giphy_stickers_for_photos");
            c4mk.A1D(z83);
            boolean z84 = inspirationConfiguration.A3G;
            c4mk.A16("should_disable_i_g_offending_stickers_warning");
            c4mk.A1D(z84);
            boolean z85 = inspirationConfiguration.A3H;
            c4mk.A16("should_disable_mentions_in_text_tool");
            c4mk.A1D(z85);
            boolean z86 = inspirationConfiguration.A3I;
            c4mk.A16("should_disable_music_stickers_for_photos");
            c4mk.A1D(z86);
            boolean z87 = inspirationConfiguration.A3J;
            c4mk.A16("should_disable_music_stickers_for_suggestions");
            c4mk.A1D(z87);
            boolean z88 = inspirationConfiguration.A3K;
            c4mk.A16("should_disable_reels_drafts");
            c4mk.A1D(z88);
            boolean z89 = inspirationConfiguration.A3L;
            c4mk.A16("should_disable_share_sheet_reset_on_resume");
            c4mk.A1D(z89);
            boolean z90 = inspirationConfiguration.A3M;
            c4mk.A16("should_disable_stories_drafts");
            c4mk.A1D(z90);
            boolean z91 = inspirationConfiguration.A3N;
            c4mk.A16("should_disable_swap_photo_on_discard");
            c4mk.A1D(z91);
            boolean z92 = inspirationConfiguration.A3O;
            c4mk.A16("should_disable_text_prompt_in_stories_editor");
            c4mk.A1D(z92);
            boolean z93 = inspirationConfiguration.A3P;
            c4mk.A16("should_display_camera_roll_effect_tooltip");
            c4mk.A1D(z93);
            boolean z94 = inspirationConfiguration.A3Q;
            c4mk.A16("should_enable_camera_roll_button");
            c4mk.A1D(z94);
            boolean z95 = inspirationConfiguration.A3R;
            c4mk.A16("should_enable_camera_settings_button");
            c4mk.A1D(z95);
            boolean z96 = inspirationConfiguration.A3S;
            c4mk.A16("should_enable_reconcile_overlays");
            c4mk.A1D(z96);
            boolean z97 = inspirationConfiguration.A3T;
            c4mk.A16("should_expand_music_pill");
            c4mk.A1D(z97);
            boolean z98 = inspirationConfiguration.A3U;
            c4mk.A16("should_finish_call_site_after_posting");
            c4mk.A1D(z98);
            boolean z99 = inspirationConfiguration.A3V;
            c4mk.A16("should_launch_vod_composer_after_timeline_editor");
            c4mk.A1D(z99);
            boolean z100 = inspirationConfiguration.A3W;
            c4mk.A16("should_log_composer_entry");
            c4mk.A1D(z100);
            boolean z101 = inspirationConfiguration.A3X;
            c4mk.A16("should_navigate_to_news_feed_after_share");
            c4mk.A1D(z101);
            boolean z102 = inspirationConfiguration.A3Y;
            c4mk.A16("should_override_render_animate_mask_effects_as_static");
            c4mk.A1D(z102);
            boolean z103 = inspirationConfiguration.A3Z;
            c4mk.A16("should_return_to_picker_from_home_base_when_discard");
            c4mk.A1D(z103);
            boolean z104 = inspirationConfiguration.A3a;
            c4mk.A16("should_select_newsfeed");
            c4mk.A1D(z104);
            boolean z105 = inspirationConfiguration.A3b;
            c4mk.A16("should_set_activity_result_after_posting");
            c4mk.A1D(z105);
            boolean z106 = inspirationConfiguration.A3c;
            c4mk.A16("should_share_to_story_only");
            c4mk.A1D(z106);
            boolean z107 = inspirationConfiguration.A3d;
            c4mk.A16("should_show_hashtag_is_applied_prompt_in_camera");
            c4mk.A1D(z107);
            boolean z108 = inspirationConfiguration.A3e;
            c4mk.A16("should_show_mini_preview");
            c4mk.A1D(z108);
            boolean z109 = inspirationConfiguration.A3f;
            c4mk.A16("should_show_music_digest_sections");
            c4mk.A1D(z109);
            boolean z110 = inspirationConfiguration.A3g;
            c4mk.A16("should_show_music_survey");
            c4mk.A1D(z110);
            boolean z111 = inspirationConfiguration.A3h;
            c4mk.A16("should_show_only_preselected_effects");
            c4mk.A1D(z111);
            boolean z112 = inspirationConfiguration.A3i;
            c4mk.A16("should_show_playlist_is_applied_prompt_in_camera");
            c4mk.A1D(z112);
            boolean z113 = inspirationConfiguration.A3j;
            c4mk.A16("should_skip_media_validation");
            c4mk.A1D(z113);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0L, "should_uplevel_a_i_tool");
            boolean z114 = inspirationConfiguration.A3k;
            c4mk.A16("should_use_birthday_spark_layout");
            c4mk.A1D(z114);
            boolean z115 = inspirationConfiguration.A3l;
            c4mk.A16("should_use_full_canvas");
            c4mk.A1D(z115);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.BFE(), C18M.A00(56));
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.BFI(), "starting_mode");
            AbstractC39481nm.A0E(c4mk, "suggested_song_id", inspirationConfiguration.A1o);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0S, "suggestion_component_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0h, "tall_screen_support_enabled_entry_point");
            AbstractC39481nm.A0E(c4mk, "target_audio_library_product", inspirationConfiguration.A1p);
            AbstractC39481nm.A0E(c4mk, "target_linked_video_id", inspirationConfiguration.A1q);
            boolean z116 = inspirationConfiguration.A3m;
            c4mk.A16("temp_builder_value_extraction_only_bypass_validation_check");
            c4mk.A1D(z116);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0t, "then_and_now_model");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.BKl(), "tracking_config");
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, inspirationConfiguration.A0B, "try_it_surface_context");
            AbstractC39481nm.A0E(c4mk, "ueg_bottom_buttons_bar_header_message", inspirationConfiguration.A1r);
            boolean z117 = inspirationConfiguration.A3n;
            c4mk.A16("use_first_party_effects_only");
            c4mk.A1D(z117);
            AbstractC39481nm.A0E(c4mk, "vod_to_reels_composer_session_id", inspirationConfiguration.A1s);
            AbstractC39481nm.A0E(c4mk, "vpv_id", inspirationConfiguration.A1t);
            AbstractC50866Og1.A1I(c4mk, "was_delayed_to_fetch_consent_state", inspirationConfiguration.A3o);
        }
    }

    public InspirationConfiguration(C54075Qnn c54075Qnn) {
        this.A1E = c54075Qnn.A1E;
        this.A09 = c54075Qnn.A09;
        this.A1v = c54075Qnn.A1v;
        this.A1F = c54075Qnn.A1F;
        this.A1G = c54075Qnn.A1G;
        this.A1H = c54075Qnn.A1H;
        this.A1I = c54075Qnn.A1I;
        this.A1w = c54075Qnn.A1w;
        this.A1x = c54075Qnn.A1x;
        this.A1y = c54075Qnn.A1y;
        this.A1z = c54075Qnn.A1z;
        this.A1J = c54075Qnn.A1J;
        this.A1K = c54075Qnn.A1K;
        this.A0s = c54075Qnn.A0s;
        this.A1L = c54075Qnn.A1L;
        String str = c54075Qnn.A1M;
        C2N6.A07(str, "cameraPostContextSource");
        this.A1M = str;
        this.A0v = c54075Qnn.A0v;
        this.A1N = c54075Qnn.A1N;
        ImmutableList immutableList = c54075Qnn.A0w;
        C2N6.A07(immutableList, "capturedMedia");
        this.A0w = immutableList;
        this.A1O = c54075Qnn.A1O;
        this.A1P = c54075Qnn.A1P;
        this.A0Y = c54075Qnn.A0Y;
        this.A0W = c54075Qnn.A0W;
        this.A1Q = c54075Qnn.A1Q;
        this.A00 = c54075Qnn.A00;
        this.A0H = c54075Qnn.A0H;
        this.A0I = c54075Qnn.A0I;
        this.A20 = c54075Qnn.A20;
        this.A21 = c54075Qnn.A21;
        this.A22 = c54075Qnn.A22;
        this.A23 = c54075Qnn.A23;
        this.A0Z = c54075Qnn.A0Z;
        this.A0M = c54075Qnn.A0M;
        this.A0i = c54075Qnn.A0i;
        this.A0a = c54075Qnn.A0a;
        this.A24 = c54075Qnn.A24;
        this.A25 = c54075Qnn.A25;
        String str2 = c54075Qnn.A1R;
        C2N6.A07(str2, "entryAnimationType");
        this.A1R = str2;
        this.A0b = c54075Qnn.A0b;
        this.A0D = c54075Qnn.A0D;
        this.A0X = c54075Qnn.A0X;
        this.A0c = c54075Qnn.A0c;
        this.A26 = c54075Qnn.A26;
        this.A0E = c54075Qnn.A0E;
        String str3 = c54075Qnn.A1S;
        C2N6.A07(str3, "hashtagId");
        this.A1S = str3;
        this.A1T = c54075Qnn.A1T;
        this.A27 = c54075Qnn.A27;
        this.A0C = c54075Qnn.A0C;
        ImmutableList immutableList2 = c54075Qnn.A0x;
        C2N6.A07(immutableList2, "initialAddYoursTemplateOverlayParams");
        this.A0x = immutableList2;
        this.A0y = c54075Qnn.A0y;
        this.A01 = c54075Qnn.A01;
        this.A1U = c54075Qnn.A1U;
        String str4 = c54075Qnn.A1V;
        C2N6.A07(str4, "initialComposerSessionId");
        this.A1V = str4;
        this.A0d = c54075Qnn.A0d;
        ImmutableList immutableList3 = c54075Qnn.A0z;
        C2N6.A07(immutableList3, "initialEffects");
        this.A0z = immutableList3;
        this.A0K = c54075Qnn.A0K;
        this.A0N = c54075Qnn.A0N;
        this.A1W = c54075Qnn.A1W;
        ImmutableList immutableList4 = c54075Qnn.A10;
        C2N6.A07(immutableList4, "initialMovableOverlayParams");
        this.A10 = immutableList4;
        this.A1X = c54075Qnn.A1X;
        this.A1A = c54075Qnn.A1A;
        this.A02 = c54075Qnn.A02;
        this.A0Q = c54075Qnn.A0Q;
        this.A0J = c54075Qnn.A0J;
        this.A0F = c54075Qnn.A0F;
        this.A0G = c54075Qnn.A0G;
        this.A0T = c54075Qnn.A0T;
        this.A0e = c54075Qnn.A0e;
        this.A0f = c54075Qnn.A0f;
        this.A11 = c54075Qnn.A11;
        this.A0j = c54075Qnn.A0j;
        this.A0O = c54075Qnn.A0O;
        this.A1B = c54075Qnn.A1B;
        this.A0l = c54075Qnn.A0l;
        this.A0P = c54075Qnn.A0P;
        this.A12 = c54075Qnn.A12;
        this.A0o = c54075Qnn.A0o;
        this.A13 = c54075Qnn.A13;
        this.A0R = c54075Qnn.A0R;
        this.A19 = c54075Qnn.A19;
        this.A0g = c54075Qnn.A0g;
        this.A28 = c54075Qnn.A28;
        this.A29 = c54075Qnn.A29;
        this.A2A = c54075Qnn.A2A;
        this.A2B = c54075Qnn.A2B;
        this.A2C = c54075Qnn.A2C;
        this.A2D = c54075Qnn.A2D;
        this.A2E = c54075Qnn.A2E;
        this.A2F = c54075Qnn.A2F;
        this.A2G = c54075Qnn.A2G;
        this.A2H = c54075Qnn.A2H;
        this.A2I = c54075Qnn.A2I;
        this.A2J = c54075Qnn.A2J;
        this.A2K = c54075Qnn.A2K;
        this.A2L = c54075Qnn.A2L;
        this.A2M = c54075Qnn.A2M;
        this.A2N = c54075Qnn.A2N;
        this.A2O = c54075Qnn.A2O;
        this.A2P = c54075Qnn.A2P;
        this.A2Q = c54075Qnn.A2Q;
        this.A2R = c54075Qnn.A2R;
        this.A2S = c54075Qnn.A2S;
        this.A2T = c54075Qnn.A2T;
        this.A2U = c54075Qnn.A2U;
        this.A2V = c54075Qnn.A2V;
        this.A2W = c54075Qnn.A2W;
        this.A2X = c54075Qnn.A2X;
        this.A2Y = c54075Qnn.A2Y;
        this.A2Z = c54075Qnn.A2Z;
        this.A2a = c54075Qnn.A2a;
        this.A2b = c54075Qnn.A2b;
        this.A2c = c54075Qnn.A2c;
        this.A2d = c54075Qnn.A2d;
        this.A2e = c54075Qnn.A2e;
        this.A2f = c54075Qnn.A2f;
        this.A2g = c54075Qnn.A2g;
        this.A2h = c54075Qnn.A2h;
        this.A2i = c54075Qnn.A2i;
        this.A2j = c54075Qnn.A2j;
        this.A2k = c54075Qnn.A2k;
        this.A2l = c54075Qnn.A2l;
        this.A2m = c54075Qnn.A2m;
        this.A2n = c54075Qnn.A2n;
        this.A2o = c54075Qnn.A2o;
        this.A2p = c54075Qnn.A2p;
        this.A2q = c54075Qnn.A2q;
        this.A2r = c54075Qnn.A2r;
        this.A2s = c54075Qnn.A2s;
        this.A2t = c54075Qnn.A2t;
        this.A2u = c54075Qnn.A2u;
        this.A2v = c54075Qnn.A2v;
        this.A2w = c54075Qnn.A2w;
        this.A2x = c54075Qnn.A2x;
        this.A2y = c54075Qnn.A2y;
        this.A2z = c54075Qnn.A2z;
        this.A30 = c54075Qnn.A30;
        this.A31 = c54075Qnn.A31;
        this.A32 = c54075Qnn.A32;
        this.A33 = c54075Qnn.A33;
        this.A34 = c54075Qnn.A34;
        this.A35 = c54075Qnn.A35;
        this.A36 = c54075Qnn.A36;
        this.A37 = c54075Qnn.A37;
        this.A05 = c54075Qnn.A05;
        this.A1D = c54075Qnn.A1D;
        this.A1Y = c54075Qnn.A1Y;
        this.A1Z = c54075Qnn.A1Z;
        this.A06 = c54075Qnn.A06;
        this.A07 = c54075Qnn.A07;
        this.A08 = c54075Qnn.A08;
        this.A1C = c54075Qnn.A1C;
        this.A0p = c54075Qnn.A0p;
        this.A14 = c54075Qnn.A14;
        this.A1a = c54075Qnn.A1a;
        this.A0k = c54075Qnn.A0k;
        this.A0V = c54075Qnn.A0V;
        this.A1b = c54075Qnn.A1b;
        this.A1c = c54075Qnn.A1c;
        this.A0u = c54075Qnn.A0u;
        this.A1d = c54075Qnn.A1d;
        this.A1e = c54075Qnn.A1e;
        ImmutableList immutableList5 = c54075Qnn.A15;
        C2N6.A07(immutableList5, "preAppliedEffects");
        this.A15 = immutableList5;
        this.A1f = c54075Qnn.A1f;
        ImmutableMap immutableMap = c54075Qnn.A18;
        C2N6.A07(immutableMap, "previouslySelectedMedia");
        this.A18 = immutableMap;
        this.A03 = c54075Qnn.A03;
        this.A0q = c54075Qnn.A0q;
        this.A0A = c54075Qnn.A0A;
        this.A1g = c54075Qnn.A1g;
        this.A1h = c54075Qnn.A1h;
        this.A1i = c54075Qnn.A1i;
        this.A1j = c54075Qnn.A1j;
        this.A16 = c54075Qnn.A16;
        this.A17 = c54075Qnn.A17;
        this.A0U = c54075Qnn.A0U;
        this.A1k = c54075Qnn.A1k;
        this.A1l = c54075Qnn.A1l;
        this.A1m = c54075Qnn.A1m;
        this.A1n = c54075Qnn.A1n;
        this.A04 = c54075Qnn.A04;
        this.A38 = c54075Qnn.A38;
        this.A39 = c54075Qnn.A39;
        this.A3A = c54075Qnn.A3A;
        this.A3B = c54075Qnn.A3B;
        this.A3C = c54075Qnn.A3C;
        this.A3D = c54075Qnn.A3D;
        this.A3E = c54075Qnn.A3E;
        this.A3F = c54075Qnn.A3F;
        this.A3G = c54075Qnn.A3G;
        this.A3H = c54075Qnn.A3H;
        this.A3I = c54075Qnn.A3I;
        this.A3J = c54075Qnn.A3J;
        this.A3K = c54075Qnn.A3K;
        this.A3L = c54075Qnn.A3L;
        this.A3M = c54075Qnn.A3M;
        this.A3N = c54075Qnn.A3N;
        this.A3O = c54075Qnn.A3O;
        this.A3P = c54075Qnn.A3P;
        this.A3Q = c54075Qnn.A3Q;
        this.A3R = c54075Qnn.A3R;
        this.A3S = c54075Qnn.A3S;
        this.A3T = c54075Qnn.A3T;
        this.A3U = c54075Qnn.A3U;
        this.A3V = c54075Qnn.A3V;
        this.A3W = c54075Qnn.A3W;
        this.A3X = c54075Qnn.A3X;
        this.A3Y = c54075Qnn.A3Y;
        this.A3Z = c54075Qnn.A3Z;
        this.A3a = c54075Qnn.A3a;
        this.A3b = c54075Qnn.A3b;
        this.A3c = c54075Qnn.A3c;
        this.A3d = c54075Qnn.A3d;
        this.A3e = c54075Qnn.A3e;
        this.A3f = c54075Qnn.A3f;
        this.A3g = c54075Qnn.A3g;
        this.A3h = c54075Qnn.A3h;
        this.A3i = c54075Qnn.A3i;
        this.A3j = c54075Qnn.A3j;
        this.A0L = c54075Qnn.A0L;
        this.A3k = c54075Qnn.A3k;
        this.A3l = c54075Qnn.A3l;
        this.A0m = c54075Qnn.A0m;
        this.A0n = c54075Qnn.A0n;
        this.A1o = c54075Qnn.A1o;
        this.A0S = c54075Qnn.A0S;
        this.A0h = c54075Qnn.A0h;
        this.A1p = c54075Qnn.A1p;
        this.A1q = c54075Qnn.A1q;
        this.A3m = c54075Qnn.A3m;
        this.A0t = c54075Qnn.A0t;
        this.A0r = c54075Qnn.A0r;
        this.A0B = c54075Qnn.A0B;
        this.A1r = c54075Qnn.A1r;
        this.A3n = c54075Qnn.A3n;
        this.A1s = c54075Qnn.A1s;
        this.A1t = c54075Qnn.A1t;
        this.A3o = c54075Qnn.A3o;
        this.A1u = Collections.unmodifiableSet(c54075Qnn.A1u);
        if (!this.A3m) {
            if (this.A2E && !this.A2n) {
                throw AnonymousClass001.A0P("Pre capture step must be enabled for capture only!");
            }
            if (this.A3c && !Al4().A0S) {
                throw AnonymousClass001.A0P("Share to story only mode should always try to use vertical toolbar!");
            }
            if (this.A08 < this.A06) {
                throw AnonymousClass001.A0P("Minimum trim duration must be equal or larger than minimum capture duration!");
            }
            if (this.A2e && (!Al4().A0S || !this.A2p)) {
                throw AnonymousClass001.A0P("The Pre/Post Capture music tool only works with the vertical tool bar");
            }
            if (this.A2i && !this.A36) {
                throw AnonymousClass001.A0P("VVP must be enabled when photo preview is disabled");
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.InterfaceC56099Rvp
    public TriState AYg() {
        if (this.A1u.contains("allowMusicStickerFor3rdPartyApp")) {
            return this.A09;
        }
        if (A3p == null) {
            synchronized (this) {
                if (A3p == null) {
                    A3p = TriState.UNSET;
                }
            }
        }
        return A3p;
    }

    @Override // p000X.InterfaceC56099Rvp
    public FLB Adf() {
        if (this.A1u.contains("cameraRollSupportedTypes")) {
            return this.A0v;
        }
        if (A47 == null) {
            synchronized (this) {
                if (A47 == null) {
                    A47 = FLB.A06;
                }
            }
        }
        return A47;
    }

    @Override // p000X.InterfaceC56099Rvp
    public Pg7 AjG() {
        if (this.A1u.contains("defaultOpenTrayInPostCaptureWhenOtherTraysAreDismissed")) {
            return this.A0I;
        }
        if (A3q == null) {
            synchronized (this) {
                if (A3q == null) {
                    A3q = Pg7.A0H;
                }
            }
        }
        return A3q;
    }

    @Override // p000X.InterfaceC56099Rvp
    public DisplayConfig AkB() {
        if (this.A1u.contains("displayConfig")) {
            return this.A0Z;
        }
        if (A3w == null) {
            synchronized (this) {
                if (A3w == null) {
                    DisplayConfig displayConfig = new DisplayConfig();
                    displayConfig.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A3w = displayConfig;
                }
            }
        }
        return A3w;
    }

    @Override // p000X.InterfaceC56099Rvp
    public EditorConfig Al4() {
        if (this.A1u.contains("editorConfig")) {
            return this.A0a;
        }
        if (A3x == null) {
            synchronized (this) {
                if (A3x == null) {
                    A3x = new EditorConfig(new C53574QOs());
                }
            }
        }
        return A3x;
    }

    @Override // p000X.InterfaceC56099Rvp
    public EntrySurfaceConfig AmW() {
        if (this.A1u.contains("entrySurfaceConfig")) {
            return this.A0b;
        }
        if (A3y == null) {
            synchronized (this) {
                if (A3y == null) {
                    EntrySurfaceConfig entrySurfaceConfig = new EntrySurfaceConfig();
                    entrySurfaceConfig.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A3y = entrySurfaceConfig;
                }
            }
        }
        return A3y;
    }

    @Override // p000X.InterfaceC56099Rvp
    public FeedAttachmentConfig AoY() {
        if (this.A1u.contains("feedAttachmentConfig")) {
            return this.A0c;
        }
        if (A3z == null) {
            synchronized (this) {
                if (A3z == null) {
                    FeedAttachmentConfig feedAttachmentConfig = new FeedAttachmentConfig();
                    feedAttachmentConfig.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A3z = feedAttachmentConfig;
                }
            }
        }
        return A3z;
    }

    @Override // p000X.InterfaceC56099Rvp
    public InitialContentConfig Asz() {
        if (this.A1u.contains("initialContentConfig")) {
            return this.A0d;
        }
        if (A40 == null) {
            synchronized (this) {
                if (A40 == null) {
                    A40 = new InitialContentConfig(null, ImmutableList.m410of());
                }
            }
        }
        return A40;
    }

    @Override // p000X.InterfaceC56099Rvp
    public EnumC52187Pes At0() {
        if (this.A1u.contains("initialFormType")) {
            return this.A0K;
        }
        if (A3r == null) {
            synchronized (this) {
                if (A3r == null) {
                    A3r = EnumC52187Pes.A0A;
                }
            }
        }
        return A3r;
    }

    @Override // p000X.InterfaceC56099Rvp
    public PhY At1() {
        if (this.A1u.contains("initialFormatMode")) {
            return this.A0N;
        }
        if (A3s == null) {
            synchronized (this) {
                if (A3s == null) {
                    A3s = PhY.A0e;
                }
            }
        }
        return A3s;
    }

    @Override // p000X.InterfaceC56099Rvp
    public InspirationVideoEditingData At3() {
        if (this.A1u.contains("initialPreCaptureVideoEditingData")) {
            return this.A0Q;
        }
        if (A3u == null) {
            synchronized (this) {
                if (A3u == null) {
                    A3u = new InspirationVideoEditingData(new C53875Qhm());
                }
            }
        }
        return A3u;
    }

    @Override // p000X.InterfaceC56099Rvp
    public ImmutableList AtY() {
        if (this.A1u.contains("inspirationFormTypes")) {
            return this.A11;
        }
        if (A48 == null) {
            synchronized (this) {
                if (A48 == null) {
                    A48 = EnumC52187Pes.A00;
                }
            }
        }
        return A48;
    }

    @Override // p000X.InterfaceC56099Rvp
    public InspirationPostAction Atb() {
        if (this.A1u.contains("inspirationPostAction")) {
            return this.A0P;
        }
        if (A3t == null) {
            synchronized (this) {
                if (A3t == null) {
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    A3t = new InspirationPostAction(EnumC52256PjB.A02, Pfm.A09, AbstractC22362AkN.A13("reason", AbstractC93764aE.A0e("action", hashSetA0x, hashSetA0x)), false, false, false, true, false, false);
                }
            }
        }
        return A3t;
    }

    @Override // p000X.InterfaceC56099Rvp
    public PeA Atj() {
        if (this.A1u.contains("instagramCrossPostingState")) {
            return this.A0g;
        }
        if (A41 == null) {
            synchronized (this) {
                if (A41 == null) {
                    A41 = PeA.A03;
                }
            }
        }
        return A41;
    }

    @Override // p000X.InterfaceC56099Rvp
    public NavigationConfig B1a() {
        if (this.A1u.contains("navigationConfig")) {
            return this.A0p;
        }
        if (A44 == null) {
            synchronized (this) {
                if (A44 == null) {
                    NavigationConfig navigationConfig = new NavigationConfig();
                    navigationConfig.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A44 = navigationConfig;
                }
            }
        }
        return A44;
    }

    @Override // p000X.InterfaceC56099Rvp
    public PeR B3M() {
        if (this.A1u.contains("openSoundSyncActionType")) {
            return this.A0V;
        }
        if (A3v == null) {
            synchronized (this) {
                if (A3v == null) {
                    A3v = PeR.A04;
                }
            }
        }
        return A3v;
    }

    @Override // p000X.InterfaceC56099Rvp
    public PublishingConfig B8A() {
        if (this.A1u.contains("publishingConfig")) {
            return this.A0q;
        }
        if (A45 == null) {
            synchronized (this) {
                if (A45 == null) {
                    PublishingConfig publishingConfig = new PublishingConfig();
                    publishingConfig.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A45 = publishingConfig;
                }
            }
        }
        return A45;
    }

    @Override // p000X.InterfaceC56099Rvp
    public ImmutableList BAd() {
        if (this.A1u.contains("requiredStyleCategories")) {
            return this.A17;
        }
        if (A49 == null) {
            synchronized (this) {
                if (A49 == null) {
                    A49 = ImmutableList.m411of((Object) "TEXT_MODE");
                }
            }
        }
        return A49;
    }

    @Override // p000X.InterfaceC56099Rvp
    public InspirationStartReason BFE() {
        if (this.A1u.contains("startReason")) {
            return this.A0m;
        }
        if (A42 == null) {
            synchronized (this) {
                if (A42 == null) {
                    A42 = QSo.A01(Pj7.A0W, EnumC52241Phl.A1D);
                }
            }
        }
        return A42;
    }

    @Override // p000X.InterfaceC56099Rvp
    public EnumC52178Pei BFI() {
        if (this.A1u.contains("startingMode")) {
            return this.A0n;
        }
        if (A43 == null) {
            synchronized (this) {
                if (A43 == null) {
                    A43 = EnumC52178Pei.A02;
                }
            }
        }
        return A43;
    }

    @Override // p000X.InterfaceC56099Rvp
    public TrackingConfig BKl() {
        if (this.A1u.contains("trackingConfig")) {
            return this.A0r;
        }
        if (A46 == null) {
            synchronized (this) {
                if (A46 == null) {
                    TrackingConfig trackingConfig = new TrackingConfig();
                    trackingConfig.A00 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A46 = trackingConfig;
                }
            }
        }
        return A46;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof InspirationConfiguration) {
                InspirationConfiguration inspirationConfiguration = (InspirationConfiguration) obj;
                if (!C24750yX.areEqual(this.A1E, inspirationConfiguration.A1E) || AYg() != inspirationConfiguration.AYg() || this.A1v != inspirationConfiguration.A1v || !C24750yX.areEqual(this.A1F, inspirationConfiguration.A1F) || !C24750yX.areEqual(this.A1G, inspirationConfiguration.A1G) || !C24750yX.areEqual(this.A1H, inspirationConfiguration.A1H) || !C24750yX.areEqual(this.A1I, inspirationConfiguration.A1I) || this.A1w != inspirationConfiguration.A1w || this.A1x != inspirationConfiguration.A1x || this.A1y != inspirationConfiguration.A1y || this.A1z != inspirationConfiguration.A1z || !C24750yX.areEqual(this.A1J, inspirationConfiguration.A1J) || !C24750yX.areEqual(this.A1K, inspirationConfiguration.A1K) || !C24750yX.areEqual(this.A0s, inspirationConfiguration.A0s) || !C24750yX.areEqual(this.A1L, inspirationConfiguration.A1L) || !C24750yX.areEqual(this.A1M, inspirationConfiguration.A1M) || Adf() != inspirationConfiguration.Adf() || !C24750yX.areEqual(this.A1N, inspirationConfiguration.A1N) || !C24750yX.areEqual(this.A0w, inspirationConfiguration.A0w) || !C24750yX.areEqual(this.A1O, inspirationConfiguration.A1O) || !C24750yX.areEqual(this.A1P, inspirationConfiguration.A1P) || this.A0Y != inspirationConfiguration.A0Y || this.A0W != inspirationConfiguration.A0W || !C24750yX.areEqual(this.A1Q, inspirationConfiguration.A1Q) || this.A00 != inspirationConfiguration.A00 || this.A0H != inspirationConfiguration.A0H || AjG() != inspirationConfiguration.AjG() || this.A20 != inspirationConfiguration.A20 || this.A21 != inspirationConfiguration.A21 || this.A22 != inspirationConfiguration.A22 || this.A23 != inspirationConfiguration.A23 || !C24750yX.areEqual(AkB(), inspirationConfiguration.AkB()) || !C24750yX.areEqual(this.A0M, inspirationConfiguration.A0M) || !C24750yX.areEqual(this.A0i, inspirationConfiguration.A0i) || !C24750yX.areEqual(Al4(), inspirationConfiguration.Al4()) || this.A24 != inspirationConfiguration.A24 || this.A25 != inspirationConfiguration.A25 || !C24750yX.areEqual(this.A1R, inspirationConfiguration.A1R) || !C24750yX.areEqual(AmW(), inspirationConfiguration.AmW()) || !C24750yX.areEqual(this.A0D, inspirationConfiguration.A0D) || !C24750yX.areEqual(this.A0X, inspirationConfiguration.A0X) || !C24750yX.areEqual(AoY(), inspirationConfiguration.AoY()) || this.A26 != inspirationConfiguration.A26 || !C24750yX.areEqual(this.A0E, inspirationConfiguration.A0E) || !C24750yX.areEqual(this.A1S, inspirationConfiguration.A1S) || !C24750yX.areEqual(this.A1T, inspirationConfiguration.A1T) || this.A27 != inspirationConfiguration.A27 || !C24750yX.areEqual(this.A0C, inspirationConfiguration.A0C) || !C24750yX.areEqual(this.A0x, inspirationConfiguration.A0x) || !C24750yX.areEqual(this.A0y, inspirationConfiguration.A0y) || this.A01 != inspirationConfiguration.A01 || !C24750yX.areEqual(this.A1U, inspirationConfiguration.A1U) || !C24750yX.areEqual(this.A1V, inspirationConfiguration.A1V) || !C24750yX.areEqual(Asz(), inspirationConfiguration.Asz()) || !C24750yX.areEqual(this.A0z, inspirationConfiguration.A0z) || At0() != inspirationConfiguration.At0() || At1() != inspirationConfiguration.At1() || !C24750yX.areEqual(this.A1W, inspirationConfiguration.A1W) || !C24750yX.areEqual(this.A10, inspirationConfiguration.A10) || !C24750yX.areEqual(this.A1X, inspirationConfiguration.A1X) || !C24750yX.areEqual(this.A1A, inspirationConfiguration.A1A) || this.A02 != inspirationConfiguration.A02 || !C24750yX.areEqual(At3(), inspirationConfiguration.At3()) || !C24750yX.areEqual(this.A0J, inspirationConfiguration.A0J) || !C24750yX.areEqual(this.A0F, inspirationConfiguration.A0F) || !C24750yX.areEqual(this.A0G, inspirationConfiguration.A0G) || !C24750yX.areEqual(this.A0T, inspirationConfiguration.A0T) || !C24750yX.areEqual(this.A0e, inspirationConfiguration.A0e) || !C24750yX.areEqual(this.A0f, inspirationConfiguration.A0f) || !C24750yX.areEqual(AtY(), inspirationConfiguration.AtY()) || !C24750yX.areEqual(this.A0j, inspirationConfiguration.A0j) || !C24750yX.areEqual(this.A0O, inspirationConfiguration.A0O) || !C24750yX.areEqual(this.A1B, inspirationConfiguration.A1B) || !C24750yX.areEqual(this.A0l, inspirationConfiguration.A0l) || !C24750yX.areEqual(Atb(), inspirationConfiguration.Atb()) || !C24750yX.areEqual(this.A12, inspirationConfiguration.A12) || !C24750yX.areEqual(this.A0o, inspirationConfiguration.A0o) || !C24750yX.areEqual(this.A13, inspirationConfiguration.A13) || !C24750yX.areEqual(this.A0R, inspirationConfiguration.A0R) || !C24750yX.areEqual(this.A19, inspirationConfiguration.A19) || Atj() != inspirationConfiguration.Atj() || this.A28 != inspirationConfiguration.A28 || this.A29 != inspirationConfiguration.A29 || this.A2A != inspirationConfiguration.A2A || this.A2B != inspirationConfiguration.A2B || this.A2C != inspirationConfiguration.A2C || this.A2D != inspirationConfiguration.A2D || this.A2E != inspirationConfiguration.A2E || this.A2F != inspirationConfiguration.A2F || this.A2G != inspirationConfiguration.A2G || this.A2H != inspirationConfiguration.A2H || this.A2I != inspirationConfiguration.A2I || this.A2J != inspirationConfiguration.A2J || this.A2K != inspirationConfiguration.A2K || this.A2L != inspirationConfiguration.A2L || this.A2M != inspirationConfiguration.A2M || this.A2N != inspirationConfiguration.A2N || this.A2O != inspirationConfiguration.A2O || this.A2P != inspirationConfiguration.A2P || this.A2Q != inspirationConfiguration.A2Q || this.A2R != inspirationConfiguration.A2R || this.A2S != inspirationConfiguration.A2S || this.A2T != inspirationConfiguration.A2T || this.A2U != inspirationConfiguration.A2U || this.A2V != inspirationConfiguration.A2V || this.A2W != inspirationConfiguration.A2W || this.A2X != inspirationConfiguration.A2X || this.A2Y != inspirationConfiguration.A2Y || this.A2Z != inspirationConfiguration.A2Z || this.A2a != inspirationConfiguration.A2a || this.A2b != inspirationConfiguration.A2b || this.A2c != inspirationConfiguration.A2c || this.A2d != inspirationConfiguration.A2d || this.A2e != inspirationConfiguration.A2e || this.A2f != inspirationConfiguration.A2f || this.A2g != inspirationConfiguration.A2g || this.A2h != inspirationConfiguration.A2h || this.A2i != inspirationConfiguration.A2i || this.A2j != inspirationConfiguration.A2j || this.A2k != inspirationConfiguration.A2k || this.A2l != inspirationConfiguration.A2l || this.A2m != inspirationConfiguration.A2m || this.A2n != inspirationConfiguration.A2n || this.A2o != inspirationConfiguration.A2o || this.A2p != inspirationConfiguration.A2p || this.A2q != inspirationConfiguration.A2q || this.A2r != inspirationConfiguration.A2r || this.A2s != inspirationConfiguration.A2s || this.A2t != inspirationConfiguration.A2t || this.A2u != inspirationConfiguration.A2u || this.A2v != inspirationConfiguration.A2v || this.A2w != inspirationConfiguration.A2w || this.A2x != inspirationConfiguration.A2x || this.A2y != inspirationConfiguration.A2y || this.A2z != inspirationConfiguration.A2z || this.A30 != inspirationConfiguration.A30 || this.A31 != inspirationConfiguration.A31 || this.A32 != inspirationConfiguration.A32 || this.A33 != inspirationConfiguration.A33 || this.A34 != inspirationConfiguration.A34 || this.A35 != inspirationConfiguration.A35 || this.A36 != inspirationConfiguration.A36 || this.A37 != inspirationConfiguration.A37 || this.A05 != inspirationConfiguration.A05 || !C24750yX.areEqual(this.A1D, inspirationConfiguration.A1D) || !C24750yX.areEqual(this.A1Y, inspirationConfiguration.A1Y) || !C24750yX.areEqual(this.A1Z, inspirationConfiguration.A1Z) || this.A06 != inspirationConfiguration.A06 || this.A07 != inspirationConfiguration.A07 || this.A08 != inspirationConfiguration.A08 || !C24750yX.areEqual(this.A1C, inspirationConfiguration.A1C) || !C24750yX.areEqual(B1a(), inspirationConfiguration.B1a()) || !C24750yX.areEqual(this.A14, inspirationConfiguration.A14) || !C24750yX.areEqual(this.A1a, inspirationConfiguration.A1a) || !C24750yX.areEqual(this.A0k, inspirationConfiguration.A0k) || B3M() != inspirationConfiguration.B3M() || !C24750yX.areEqual(this.A1b, inspirationConfiguration.A1b) || !C24750yX.areEqual(this.A1c, inspirationConfiguration.A1c) || !C24750yX.areEqual(this.A0u, inspirationConfiguration.A0u) || !C24750yX.areEqual(this.A1d, inspirationConfiguration.A1d) || !C24750yX.areEqual(this.A1e, inspirationConfiguration.A1e) || !C24750yX.areEqual(this.A15, inspirationConfiguration.A15) || !C24750yX.areEqual(this.A1f, inspirationConfiguration.A1f) || !C24750yX.areEqual(this.A18, inspirationConfiguration.A18) || this.A03 != inspirationConfiguration.A03 || !C24750yX.areEqual(B8A(), inspirationConfiguration.B8A()) || !C24750yX.areEqual(this.A0A, inspirationConfiguration.A0A) || !C24750yX.areEqual(this.A1g, inspirationConfiguration.A1g) || !C24750yX.areEqual(this.A1h, inspirationConfiguration.A1h) || !C24750yX.areEqual(this.A1i, inspirationConfiguration.A1i) || !C24750yX.areEqual(this.A1j, inspirationConfiguration.A1j) || !C24750yX.areEqual(this.A16, inspirationConfiguration.A16) || !C24750yX.areEqual(BAd(), inspirationConfiguration.BAd()) || !C24750yX.areEqual(this.A0U, inspirationConfiguration.A0U) || !C24750yX.areEqual(this.A1k, inspirationConfiguration.A1k) || !C24750yX.areEqual(this.A1l, inspirationConfiguration.A1l) || !C24750yX.areEqual(this.A1m, inspirationConfiguration.A1m) || !C24750yX.areEqual(this.A1n, inspirationConfiguration.A1n) || this.A04 != inspirationConfiguration.A04 || this.A38 != inspirationConfiguration.A38 || this.A39 != inspirationConfiguration.A39 || this.A3A != inspirationConfiguration.A3A || this.A3B != inspirationConfiguration.A3B || this.A3C != inspirationConfiguration.A3C || this.A3D != inspirationConfiguration.A3D || this.A3E != inspirationConfiguration.A3E || this.A3F != inspirationConfiguration.A3F || this.A3G != inspirationConfiguration.A3G || this.A3H != inspirationConfiguration.A3H || this.A3I != inspirationConfiguration.A3I || this.A3J != inspirationConfiguration.A3J || this.A3K != inspirationConfiguration.A3K || this.A3L != inspirationConfiguration.A3L || this.A3M != inspirationConfiguration.A3M || this.A3N != inspirationConfiguration.A3N || this.A3O != inspirationConfiguration.A3O || this.A3P != inspirationConfiguration.A3P || this.A3Q != inspirationConfiguration.A3Q || this.A3R != inspirationConfiguration.A3R || this.A3S != inspirationConfiguration.A3S || this.A3T != inspirationConfiguration.A3T || this.A3U != inspirationConfiguration.A3U || this.A3V != inspirationConfiguration.A3V || this.A3W != inspirationConfiguration.A3W || this.A3X != inspirationConfiguration.A3X || this.A3Y != inspirationConfiguration.A3Y || this.A3Z != inspirationConfiguration.A3Z || this.A3a != inspirationConfiguration.A3a || this.A3b != inspirationConfiguration.A3b || this.A3c != inspirationConfiguration.A3c || this.A3d != inspirationConfiguration.A3d || this.A3e != inspirationConfiguration.A3e || this.A3f != inspirationConfiguration.A3f || this.A3g != inspirationConfiguration.A3g || this.A3h != inspirationConfiguration.A3h || this.A3i != inspirationConfiguration.A3i || this.A3j != inspirationConfiguration.A3j || this.A0L != inspirationConfiguration.A0L || this.A3k != inspirationConfiguration.A3k || this.A3l != inspirationConfiguration.A3l || !C24750yX.areEqual(BFE(), inspirationConfiguration.BFE()) || BFI() != inspirationConfiguration.BFI() || !C24750yX.areEqual(this.A1o, inspirationConfiguration.A1o) || !C24750yX.areEqual(this.A0S, inspirationConfiguration.A0S) || this.A0h != inspirationConfiguration.A0h || !C24750yX.areEqual(this.A1p, inspirationConfiguration.A1p) || !C24750yX.areEqual(this.A1q, inspirationConfiguration.A1q) || this.A3m != inspirationConfiguration.A3m || !C24750yX.areEqual(this.A0t, inspirationConfiguration.A0t) || !C24750yX.areEqual(BKl(), inspirationConfiguration.BKl()) || !C24750yX.areEqual(this.A0B, inspirationConfiguration.A0B) || !C24750yX.areEqual(this.A1r, inspirationConfiguration.A1r) || this.A3n != inspirationConfiguration.A3n || !C24750yX.areEqual(this.A1s, inspirationConfiguration.A1s) || !C24750yX.areEqual(this.A1t, inspirationConfiguration.A1t) || this.A3o != inspirationConfiguration.A3o) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A1t, C2N6.A04(this.A1s, C2N6.A02(C2N6.A04(this.A1r, C2N6.A04(this.A0B, C2N6.A04(BKl(), C2N6.A04(this.A0t, C2N6.A02(C2N6.A04(this.A1q, C2N6.A04(this.A1p, (C2N6.A04(this.A0S, C2N6.A04(this.A1o, (C2N6.A04(BFE(), C2N6.A02(C2N6.A02((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A1n, C2N6.A04(this.A1m, C2N6.A04(this.A1l, C2N6.A04(this.A1k, C2N6.A04(this.A0U, C2N6.A04(BAd(), C2N6.A04(this.A16, C2N6.A04(this.A1j, C2N6.A04(this.A1i, C2N6.A04(this.A1h, C2N6.A04(this.A1g, C2N6.A04(this.A0A, C2N6.A04(B8A(), (C2N6.A04(this.A18, C2N6.A04(this.A1f, C2N6.A04(this.A15, C2N6.A04(this.A1e, C2N6.A04(this.A1d, C2N6.A04(this.A0u, C2N6.A04(this.A1c, C2N6.A04(this.A1b, (C2N6.A04(this.A0k, C2N6.A04(this.A1a, C2N6.A04(this.A14, C2N6.A04(B1a(), C2N6.A04(this.A1C, C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A04(this.A1Z, C2N6.A04(this.A1Y, C2N6.A04(this.A1D, C2N6.A01(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((C2N6.A04(this.A19, C2N6.A04(this.A0R, C2N6.A04(this.A13, C2N6.A04(this.A0o, C2N6.A04(this.A12, C2N6.A04(Atb(), C2N6.A04(this.A0l, C2N6.A04(this.A1B, C2N6.A04(this.A0O, C2N6.A04(this.A0j, C2N6.A04(AtY(), C2N6.A04(this.A0f, C2N6.A04(this.A0e, C2N6.A04(this.A0T, C2N6.A04(this.A0G, C2N6.A04(this.A0F, C2N6.A04(this.A0J, C2N6.A04(At3(), (C2N6.A04(this.A1A, C2N6.A04(this.A1X, C2N6.A04(this.A10, C2N6.A04(this.A1W, (((C2N6.A04(this.A0z, C2N6.A04(Asz(), C2N6.A04(this.A1V, C2N6.A04(this.A1U, (C2N6.A04(this.A0y, C2N6.A04(this.A0x, C2N6.A04(this.A0C, C2N6.A02(C2N6.A04(this.A1T, C2N6.A04(this.A1S, C2N6.A04(this.A0E, C2N6.A02(C2N6.A04(AoY(), C2N6.A04(this.A0X, C2N6.A04(this.A0D, C2N6.A04(AmW(), C2N6.A04(this.A1R, C2N6.A02(C2N6.A02(C2N6.A04(Al4(), C2N6.A04(this.A0i, C2N6.A04(this.A0M, C2N6.A04(AkB(), C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02((((((C2N6.A04(this.A1Q, (((C2N6.A04(this.A1P, C2N6.A04(this.A1O, C2N6.A04(this.A0w, C2N6.A04(this.A1N, (C2N6.A04(this.A1M, C2N6.A04(this.A1L, C2N6.A04(this.A0s, C2N6.A04(this.A1K, C2N6.A04(this.A1J, C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A1I, C2N6.A04(this.A1H, C2N6.A04(this.A1G, C2N6.A04(this.A1F, C2N6.A02((C2N6.A03(this.A1E) * 31) + AbstractC165647oU.A08(AYg()), this.A1v))))), this.A1w), this.A1x), this.A1y), this.A1z)))))) * 31) + AbstractC165647oU.A08(Adf()))))) * 31) + AbstractC165647oU.A08(this.A0Y)) * 31) + AbstractC165647oU.A08(this.A0W)) * 31) + this.A00) * 31) + AbstractC165647oU.A08(this.A0H)) * 31) + AbstractC165647oU.A08(AjG()), this.A20), this.A21), this.A22), this.A23))))), this.A24), this.A25)))))), this.A26)))), this.A27)))) * 31) + this.A01)))) * 31) + AbstractC165647oU.A08(At0())) * 31) + AbstractC165647oU.A08(At1()))))) * 31) + this.A02)))))))))))))))))) * 31) + AbstractC165647oU.A08(Atj()), this.A28), this.A29), this.A2A), this.A2B), this.A2C), this.A2D), this.A2E), this.A2F), this.A2G), this.A2H), this.A2I), this.A2J), this.A2K), this.A2L), this.A2M), this.A2N), this.A2O), this.A2P), this.A2Q), this.A2R), this.A2S), this.A2T), this.A2U), this.A2V), this.A2W), this.A2X), this.A2Y), this.A2Z), this.A2a), this.A2b), this.A2c), this.A2d), this.A2e), this.A2f), this.A2g), this.A2h), this.A2i), this.A2j), this.A2k), this.A2l), this.A2m), this.A2n), this.A2o), this.A2p), this.A2q), this.A2r), this.A2s), this.A2t), this.A2u), this.A2v), this.A2w), this.A2x), this.A2y), this.A2z), this.A30), this.A31), this.A32), this.A33), this.A34), this.A35), this.A36), this.A37), this.A05)))), this.A06), this.A07), this.A08)))))) * 31) + AbstractC165647oU.A08(B3M()))))))))) * 31) + this.A03))))))))))))) * 31) + this.A04, this.A38), this.A39), this.A3A), this.A3B), this.A3C), this.A3D), this.A3E), this.A3F), this.A3G), this.A3H), this.A3I), this.A3J), this.A3K), this.A3L), this.A3M), this.A3N), this.A3O), this.A3P), this.A3Q), this.A3R), this.A3S), this.A3T), this.A3U), this.A3V), this.A3W), this.A3X), this.A3Y), this.A3Z), this.A3a), this.A3b), this.A3c), this.A3d), this.A3e), this.A3f), this.A3g), this.A3h), this.A3i), this.A3j) * 31) + AbstractC165647oU.A08(this.A0L), this.A3k), this.A3l)) * 31) + AbstractC165647oU.A08(BFI()))) * 31) + ECJ.A01(this.A0h))), this.A3m))))), this.A3n))), this.A3o);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("InspirationConfiguration{aggregationPageSessionId=");
        sbA0k.append(this.A1E);
        sbA0k.append(", allowMusicStickerFor3rdPartyApp=");
        sbA0k.append(AYg());
        sbA0k.append(", allowsBoxCropMode=");
        sbA0k.append(this.A1v);
        sbA0k.append(", arGameCameraType=");
        sbA0k.append(this.A1F);
        sbA0k.append(", arGameID=");
        sbA0k.append(this.A1G);
        sbA0k.append(", arGamePayload=");
        sbA0k.append(this.A1H);
        sbA0k.append(", arGamePromiseId=");
        sbA0k.append(this.A1I);
        sbA0k.append(", areAvatarStickersDisabled=");
        sbA0k.append(this.A1w);
        sbA0k.append(", areButtonLabelsClickable=");
        sbA0k.append(this.A1x);
        sbA0k.append(", areProgrammaticStickersDisabled=");
        sbA0k.append(this.A1y);
        sbA0k.append(", areReactionStickersDisabled=");
        sbA0k.append(this.A1z);
        sbA0k.append(", artistId=");
        sbA0k.append(this.A1J);
        sbA0k.append(AbstractC44809L6o.A00(170));
        sbA0k.append(this.A1K);
        sbA0k.append(", birthdayModel=");
        sbA0k.append(this.A0s);
        sbA0k.append(", cameraButtonTooltipDescriptionText=");
        sbA0k.append(this.A1L);
        sbA0k.append(", cameraPostContextSource=");
        sbA0k.append(this.A1M);
        sbA0k.append(", cameraRollSupportedTypes=");
        sbA0k.append(Adf());
        sbA0k.append(", campaignId=");
        sbA0k.append(this.A1N);
        sbA0k.append(", capturedMedia=");
        sbA0k.append(this.A0w);
        sbA0k.append(", challengeId=");
        sbA0k.append(this.A1O);
        sbA0k.append(", challengePrompt=");
        sbA0k.append(this.A1P);
        sbA0k.append(", closeCameraTransition=");
        sbA0k.append(this.A0Y);
        sbA0k.append(", composerSourceScreen=");
        sbA0k.append(this.A0W);
        sbA0k.append(", defaultEffectsTrayCategory=");
        sbA0k.append(this.A1Q);
        sbA0k.append(", defaultGestureLayoutVisibility=");
        sbA0k.append(this.A00);
        sbA0k.append(", defaultOpenTray=");
        sbA0k.append(this.A0H);
        sbA0k.append(", defaultOpenTrayInPostCaptureWhenOtherTraysAreDismissed=");
        sbA0k.append(AjG());
        sbA0k.append(", disableAutoAddMusicBackground=");
        sbA0k.append(this.A20);
        sbA0k.append(", disableCanvasLetterboxing=");
        sbA0k.append(this.A21);
        sbA0k.append(", disableSSIMCalculation=");
        sbA0k.append(this.A22);
        sbA0k.append(", disableVirtualVideoPlayer=");
        sbA0k.append(this.A23);
        sbA0k.append(", displayConfig=");
        sbA0k.append(AkB());
        sbA0k.append(", downloadRemoteMediaInUEGModel=");
        sbA0k.append(this.A0M);
        sbA0k.append(", draftTrackingInfo=");
        sbA0k.append(this.A0i);
        sbA0k.append(", editorConfig=");
        sbA0k.append(Al4());
        sbA0k.append(", enableCameraMovableOverlays=");
        sbA0k.append(this.A24);
        sbA0k.append(", enableNewEffectsInLive=");
        sbA0k.append(this.A25);
        sbA0k.append(", entryAnimationType=");
        sbA0k.append(this.A1R);
        sbA0k.append(", entrySurfaceConfig=");
        sbA0k.append(AmW());
        sbA0k.append(", eventsInspirationConfiguration=");
        sbA0k.append(this.A0D);
        sbA0k.append(", facecastConfiguration=");
        sbA0k.append(this.A0X);
        sbA0k.append(", feedAttachmentConfig=");
        sbA0k.append(AoY());
        sbA0k.append(", forceShowNoEditNux=");
        sbA0k.append(this.A26);
        sbA0k.append(", goodwillInspirationComposerLoggingParams=");
        sbA0k.append(this.A0E);
        sbA0k.append(", hashtagId=");
        sbA0k.append(this.A1S);
        sbA0k.append(", hashtagName=");
        sbA0k.append(this.A1T);
        sbA0k.append(", hideReelsBranding=");
        sbA0k.append(this.A27);
        sbA0k.append(", igDownstreamXpostMetaData=");
        sbA0k.append(this.A0C);
        sbA0k.append(", initialAddYoursTemplateOverlayParams=");
        sbA0k.append(this.A0x);
        sbA0k.append(", initialAdditionalRemixableVideoAssetMetaData=");
        sbA0k.append(this.A0y);
        sbA0k.append(", initialAudioSourceType=");
        sbA0k.append(this.A01);
        sbA0k.append(", initialBackdropUri=");
        sbA0k.append(this.A1U);
        sbA0k.append(", initialComposerSessionId=");
        sbA0k.append(this.A1V);
        sbA0k.append(", initialContentConfig=");
        sbA0k.append(Asz());
        sbA0k.append(", initialEffects=");
        sbA0k.append(this.A0z);
        sbA0k.append(", initialFormType=");
        sbA0k.append(At0());
        sbA0k.append(", initialFormatMode=");
        sbA0k.append(At1());
        sbA0k.append(", initialImaginePrompt=");
        sbA0k.append(this.A1W);
        sbA0k.append(", initialMovableOverlayParams=");
        sbA0k.append(this.A10);
        sbA0k.append(", initialMusicAssetId=");
        sbA0k.append(this.A1X);
        sbA0k.append(", initialMusicAssetStyle=");
        sbA0k.append(this.A1A);
        sbA0k.append(", initialMusicStartTimeMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", initialPreCaptureVideoEditingData=");
        sbA0k.append(At3());
        sbA0k.append(", initialRemixData=");
        sbA0k.append(this.A0J);
        sbA0k.append(", initialTextForShareSheet=");
        sbA0k.append(this.A0F);
        sbA0k.append(", initialTextForStructuredComposer=");
        sbA0k.append(this.A0G);
        sbA0k.append(", initialTextForTextToolParams=");
        sbA0k.append(this.A0T);
        sbA0k.append(", inspirationArAdsConfiguration=");
        sbA0k.append(this.A0e);
        sbA0k.append(", inspirationCameraConfiguration=");
        sbA0k.append(this.A0f);
        sbA0k.append(", inspirationFormTypes=");
        sbA0k.append(AtY());
        sbA0k.append(", inspirationMultiCaptureReshootConfiguration=");
        sbA0k.append(this.A0j);
        sbA0k.append(", inspirationMultiCaptureState=");
        sbA0k.append(this.A0O);
        sbA0k.append(", inspirationNavigationButtonType=");
        sbA0k.append(this.A1B);
        sbA0k.append(", inspirationPerfConfiguration=");
        sbA0k.append(this.A0l);
        sbA0k.append(", inspirationPostAction=");
        sbA0k.append(Atb());
        sbA0k.append(", inspirationSproutAllowList=");
        sbA0k.append(this.A12);
        sbA0k.append(", inspirationStorySourceMetadata=");
        sbA0k.append(this.A0o);
        sbA0k.append(", inspirationTemplateSuggestions=");
        sbA0k.append(this.A13);
        sbA0k.append(", inspirationVideoTemplate=");
        sbA0k.append(this.A0R);
        sbA0k.append(", inspirationZoomCropGestureAutoZoomScale=");
        sbA0k.append(this.A19);
        sbA0k.append(", instagramCrossPostingState=");
        sbA0k.append(Atj());
        sbA0k.append(", isArGameEffect=");
        sbA0k.append(this.A28);
        sbA0k.append(", isAttributedMusic=");
        sbA0k.append(this.A29);
        sbA0k.append(", isAutoAttributedLicensedMusic=");
        sbA0k.append(this.A2A);
        sbA0k.append(", isAutoCreatedReel=");
        sbA0k.append(this.A2B);
        sbA0k.append(", isAvatarStoryStickerModeEnabled=");
        sbA0k.append(this.A2C);
        sbA0k.append(", isCameraRollEnabled=");
        sbA0k.append(this.A2D);
        sbA0k.append(", isCaptureOnly=");
        sbA0k.append(this.A2E);
        sbA0k.append(", isCollageEnabled=");
        sbA0k.append(this.A2F);
        sbA0k.append(", isCrossPlatformMentionStickerEnabled=");
        sbA0k.append(this.A2G);
        sbA0k.append(", isEffectsEnabled=");
        sbA0k.append(this.A2H);
        sbA0k.append(", isEffectsUnificationCameraLayoutInShortsEnabled=");
        sbA0k.append(this.A2I);
        sbA0k.append(", isFromCameraCapture=");
        sbA0k.append(this.A2J);
        sbA0k.append(", isFromFeedComposer=");
        sbA0k.append(this.A2K);
        sbA0k.append(", isFromHomebase=");
        sbA0k.append(this.A2L);
        sbA0k.append(", isFromNotification=");
        sbA0k.append(this.A2M);
        sbA0k.append(", isFromReelsDraft=");
        sbA0k.append(this.A2N);
        sbA0k.append(", isFromStoryViewer=");
        sbA0k.append(this.A2O);
        sbA0k.append(", isGreenScreenEnabled=");
        sbA0k.append(this.A2P);
        sbA0k.append(", isGreenScreenEnabledForMimicry=");
        sbA0k.append(this.A2Q);
        sbA0k.append(", isImmersiveReelsReshare=");
        sbA0k.append(this.A2R);
        sbA0k.append(", isInlineEffectsTrayEnabled=");
        sbA0k.append(this.A2S);
        sbA0k.append(", isLandscapeOrientationEnabled=");
        sbA0k.append(this.A2T);
        sbA0k.append(", isLaunchedFromCameraShortcut=");
        sbA0k.append(this.A2U);
        sbA0k.append(", isLazyStickerStylesLoadingEnabled=");
        sbA0k.append(this.A2V);
        sbA0k.append(", isMagicMontageEnabled=");
        sbA0k.append(this.A2W);
        sbA0k.append(", isMoments=");
        sbA0k.append(this.A2X);
        sbA0k.append(", isMultiCaptureTimelineEditorEnabled=");
        sbA0k.append(this.A2Y);
        sbA0k.append(", isMultimediaEnabled=");
        sbA0k.append(this.A2Z);
        sbA0k.append(", isMusicEnabledOnSavedShortVideos=");
        sbA0k.append(this.A2a);
        sbA0k.append(", isMusicFirstSoundSyncFlowEnabled=");
        sbA0k.append(this.A2b);
        sbA0k.append(", isMusicStickerEnabled=");
        sbA0k.append(this.A2c);
        sbA0k.append(", isMusicToolDisabledOverride=");
        sbA0k.append(this.A2d);
        sbA0k.append(", isMusicToolEnabled=");
        sbA0k.append(this.A2e);
        sbA0k.append(", isNonCrossPostableIGStickersDisabled=");
        sbA0k.append(this.A2f);
        sbA0k.append(", isPhotoCollageOptionEnabledOnly=");
        sbA0k.append(this.A2g);
        sbA0k.append(", isPhotoImportEnabled=");
        sbA0k.append(this.A2h);
        sbA0k.append(", isPhotoPreviewDisabled=");
        sbA0k.append(this.A2i);
        sbA0k.append(", isPhotoStickerPopupMenuEnabled=");
        sbA0k.append(this.A2j);
        sbA0k.append(", isPostCaptureEffectsEnabled=");
        sbA0k.append(this.A2k);
        sbA0k.append(", isPostLevelMusicEnabled=");
        sbA0k.append(this.A2l);
        sbA0k.append(", isPreCaptureBugReportingEnabled=");
        sbA0k.append(this.A2m);
        sbA0k.append(", isPreCaptureStepEnabled=");
        sbA0k.append(this.A2n);
        sbA0k.append(", isPreCaptureVideoSpeedToolEnabled=");
        sbA0k.append(this.A2o);
        sbA0k.append(", isPrecaptureVerticalToolbarEnabled=");
        sbA0k.append(this.A2p);
        sbA0k.append(", isRMSCollageEnabled=");
        sbA0k.append(this.A2q);
        sbA0k.append(", isRMSUseCaseEnabled=");
        sbA0k.append(this.A2r);
        sbA0k.append(", isReactionReels=");
        sbA0k.append(this.A2s);
        sbA0k.append(", isReadyMadeSuggestedStories=");
        sbA0k.append(this.A2t);
        sbA0k.append(", isReelsGalleryMultiSelectEnabled=");
        sbA0k.append(this.A2u);
        sbA0k.append(", isReelsPreCaptureEffectsSystemEnabled=");
        sbA0k.append(this.A2v);
        sbA0k.append(", isSessionSaverDisabled=");
        sbA0k.append(this.A2w);
        sbA0k.append(", isStickerPrefetchDisabled=");
        sbA0k.append(this.A2x);
        sbA0k.append(", isStoriesImagineEnabled=");
        sbA0k.append(this.A2y);
        sbA0k.append(", isStoriesRecap=");
        sbA0k.append(this.A2z);
        sbA0k.append(", isStoryMenuButtonDisabled=");
        sbA0k.append(this.A30);
        sbA0k.append(", isSuggestionStickerTrayDisabled=");
        sbA0k.append(this.A31);
        sbA0k.append(", isTextEnabled=");
        sbA0k.append(this.A32);
        sbA0k.append(", isTextToolMentionDisabled=");
        sbA0k.append(this.A33);
        sbA0k.append(", isTryMetaAiImagineStickerDisabled=");
        sbA0k.append(this.A34);
        sbA0k.append(", isUegCaptionButtonEnabled=");
        sbA0k.append(this.A35);
        sbA0k.append(", isVirtualVideoPlayerEnabled=");
        sbA0k.append(this.A36);
        sbA0k.append(", isXPostToIGDisabled=");
        sbA0k.append(this.A37);
        sbA0k.append(", maxTrimmingDurationMs=");
        sbA0k.append(this.A05);
        sbA0k.append(", maxVideoDurationMsOverride=");
        sbA0k.append(this.A1D);
        sbA0k.append(", messagingEntryPointData=");
        sbA0k.append(this.A1Y);
        sbA0k.append(", midcardRankingTrackingString=");
        sbA0k.append(this.A1Z);
        sbA0k.append(", minCaptureDurationMs=");
        sbA0k.append(this.A06);
        sbA0k.append(", minExtraDurationMsForTrimmingEligibility=");
        sbA0k.append(this.A07);
        sbA0k.append(", minTrimmingDurationMs=");
        sbA0k.append(this.A08);
        sbA0k.append(", musicStickerStyleOverride=");
        sbA0k.append(this.A1C);
        sbA0k.append(", navigationConfig=");
        sbA0k.append(B1a());
        sbA0k.append(", newReleasesClusterIds=");
        sbA0k.append(this.A14);
        sbA0k.append(", notifType=");
        sbA0k.append(this.A1a);
        sbA0k.append(", nuxConfiguration=");
        sbA0k.append(this.A0k);
        sbA0k.append(", openSoundSyncActionType=");
        sbA0k.append(B3M());
        sbA0k.append(", photosToReelsOriginatingMediaId=");
        sbA0k.append(this.A1b);
        sbA0k.append(", placeholderTextGratitude=");
        sbA0k.append(this.A1c);
        sbA0k.append(", platformCameraShareConfiguration=");
        sbA0k.append(this.A0u);
        sbA0k.append(", playlistId=");
        sbA0k.append(this.A1d);
        sbA0k.append(", playlistName=");
        sbA0k.append(this.A1e);
        sbA0k.append(", preAppliedEffects=");
        sbA0k.append(this.A15);
        sbA0k.append(", preselectedShareToChannelThreadId=");
        sbA0k.append(this.A1f);
        sbA0k.append(", previouslySelectedMedia=");
        sbA0k.append(this.A18);
        sbA0k.append(", progressBarStyle=");
        sbA0k.append(this.A03);
        sbA0k.append(", publishingConfig=");
        sbA0k.append(B8A());
        sbA0k.append(", readyMadeSuggestionModel=");
        sbA0k.append(this.A0A);
        sbA0k.append(", reasonsFailed=");
        sbA0k.append(this.A1g);
        sbA0k.append(", recommendationMediaHint=");
        sbA0k.append(this.A1h);
        sbA0k.append(", reelEditorSessionId=");
        sbA0k.append(this.A1i);
        sbA0k.append(", reelsConsumptionTracking=");
        sbA0k.append(this.A1j);
        sbA0k.append(", remoteAutoCreatedReelMediaItems=");
        sbA0k.append(this.A16);
        sbA0k.append(", requiredStyleCategories=");
        sbA0k.append(BAd());
        sbA0k.append(", reshareToStoryMetadata=");
        sbA0k.append(this.A0U);
        sbA0k.append(", searchText=");
        sbA0k.append(this.A1k);
        sbA0k.append(", selectedAffiliateLinkProductId=");
        sbA0k.append(this.A1l);
        sbA0k.append(", selectedAffiliateLinkProductName=");
        sbA0k.append(this.A1m);
        sbA0k.append(", selectedAffiliateLinkUrl=");
        sbA0k.append(this.A1n);
        sbA0k.append(", selectedMediaItemIndex=");
        sbA0k.append(this.A04);
        sbA0k.append(", shouldAddPresetOverlaysInPhotoCollage=");
        sbA0k.append(this.A38);
        sbA0k.append(", shouldAddPresetStickersWhenExistingStickersArePresent=");
        sbA0k.append(this.A39);
        sbA0k.append(", shouldCreateReelFromVodFragmentAfterTimelineEditor=");
        sbA0k.append(this.A3A);
        sbA0k.append(", shouldDisableAiTextSuggestions=");
        sbA0k.append(this.A3B);
        sbA0k.append(", shouldDisableCameraRollSettingsButton=");
        sbA0k.append(this.A3C);
        sbA0k.append(", shouldDisableCreateSticker=");
        sbA0k.append(this.A3D);
        sbA0k.append(", shouldDisableEffectSwitching=");
        sbA0k.append(this.A3E);
        sbA0k.append(", shouldDisableGiphyStickersForPhotos=");
        sbA0k.append(this.A3F);
        sbA0k.append(", shouldDisableIGOffendingStickersWarning=");
        sbA0k.append(this.A3G);
        sbA0k.append(", shouldDisableMentionsInTextTool=");
        sbA0k.append(this.A3H);
        sbA0k.append(", shouldDisableMusicStickersForPhotos=");
        sbA0k.append(this.A3I);
        sbA0k.append(", shouldDisableMusicStickersForSuggestions=");
        sbA0k.append(this.A3J);
        sbA0k.append(", shouldDisableReelsDrafts=");
        sbA0k.append(this.A3K);
        sbA0k.append(", shouldDisableShareSheetResetOnResume=");
        sbA0k.append(this.A3L);
        sbA0k.append(", shouldDisableStoriesDrafts=");
        sbA0k.append(this.A3M);
        sbA0k.append(", shouldDisableSwapPhotoOnDiscard=");
        sbA0k.append(this.A3N);
        sbA0k.append(", shouldDisableTextPromptInStoriesEditor=");
        sbA0k.append(this.A3O);
        sbA0k.append(", shouldDisplayCameraRollEffectTooltip=");
        sbA0k.append(this.A3P);
        sbA0k.append(", shouldEnableCameraRollButton=");
        sbA0k.append(this.A3Q);
        sbA0k.append(", shouldEnableCameraSettingsButton=");
        sbA0k.append(this.A3R);
        sbA0k.append(", shouldEnableReconcileOverlays=");
        sbA0k.append(this.A3S);
        sbA0k.append(", shouldExpandMusicPill=");
        sbA0k.append(this.A3T);
        sbA0k.append(", shouldFinishCallSiteAfterPosting=");
        sbA0k.append(this.A3U);
        sbA0k.append(", shouldLaunchVodComposerAfterTimelineEditor=");
        sbA0k.append(this.A3V);
        sbA0k.append(", shouldLogComposerEntry=");
        sbA0k.append(this.A3W);
        sbA0k.append(", shouldNavigateToNewsFeedAfterShare=");
        sbA0k.append(this.A3X);
        sbA0k.append(", shouldOverrideRenderAnimateMaskEffectsAsStatic=");
        sbA0k.append(this.A3Y);
        sbA0k.append(", shouldReturnToPickerFromHomeBaseWhenDiscard=");
        sbA0k.append(this.A3Z);
        sbA0k.append(", shouldSelectNewsfeed=");
        sbA0k.append(this.A3a);
        sbA0k.append(", shouldSetActivityResultAfterPosting=");
        sbA0k.append(this.A3b);
        sbA0k.append(", shouldShareToStoryOnly=");
        sbA0k.append(this.A3c);
        sbA0k.append(", shouldShowHashtagIsAppliedPromptInCamera=");
        sbA0k.append(this.A3d);
        sbA0k.append(", shouldShowMiniPreview=");
        sbA0k.append(this.A3e);
        sbA0k.append(", shouldShowMusicDigestSections=");
        sbA0k.append(this.A3f);
        sbA0k.append(", shouldShowMusicSurvey=");
        sbA0k.append(this.A3g);
        sbA0k.append(", shouldShowOnlyPreselectedEffects=");
        sbA0k.append(this.A3h);
        sbA0k.append(", shouldShowPlaylistIsAppliedPromptInCamera=");
        sbA0k.append(this.A3i);
        sbA0k.append(", shouldSkipMediaValidation=");
        sbA0k.append(this.A3j);
        sbA0k.append(", shouldUplevelAITool=");
        sbA0k.append(this.A0L);
        sbA0k.append(", shouldUseBirthdaySparkLayout=");
        sbA0k.append(this.A3k);
        sbA0k.append(", shouldUseFullCanvas=");
        sbA0k.append(this.A3l);
        sbA0k.append(", startReason=");
        sbA0k.append(BFE());
        sbA0k.append(", startingMode=");
        sbA0k.append(BFI());
        sbA0k.append(", suggestedSongId=");
        sbA0k.append(this.A1o);
        sbA0k.append(", suggestionComponentModel=");
        sbA0k.append(this.A0S);
        sbA0k.append(", tallScreenSupportEnabledEntryPoint=");
        sbA0k.append(this.A0h);
        sbA0k.append(", targetAudioLibraryProduct=");
        sbA0k.append(this.A1p);
        sbA0k.append(", targetLinkedVideoId=");
        sbA0k.append(this.A1q);
        sbA0k.append(", tempBuilderValueExtractionOnlyBypassValidationCheck=");
        sbA0k.append(this.A3m);
        sbA0k.append(", thenAndNowModel=");
        sbA0k.append(this.A0t);
        sbA0k.append(", trackingConfig=");
        sbA0k.append(BKl());
        sbA0k.append(", tryItSurfaceContext=");
        sbA0k.append(this.A0B);
        sbA0k.append(", uegBottomButtonsBarHeaderMessage=");
        sbA0k.append(this.A1r);
        sbA0k.append(", useFirstPartyEffectsOnly=");
        sbA0k.append(this.A3n);
        sbA0k.append(", vodToReelsComposerSessionId=");
        sbA0k.append(this.A1s);
        sbA0k.append(", vpvId=");
        sbA0k.append(this.A1t);
        sbA0k.append(", wasDelayedToFetchConsentState=");
        return AbstractC165647oU.A0c(sbA0k, this.A3o);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C18P.A10(parcel, this.A1E);
        C18P.A0x(parcel, this.A09);
        parcel.writeInt(this.A1v ? 1 : 0);
        C18P.A10(parcel, this.A1F);
        C18P.A10(parcel, this.A1G);
        C18P.A10(parcel, this.A1H);
        C18P.A10(parcel, this.A1I);
        parcel.writeInt(this.A1w ? 1 : 0);
        parcel.writeInt(this.A1x ? 1 : 0);
        parcel.writeInt(this.A1y ? 1 : 0);
        parcel.writeInt(this.A1z ? 1 : 0);
        C18P.A10(parcel, this.A1J);
        C18P.A10(parcel, this.A1K);
        InspirationBirthdayModel inspirationBirthdayModel = this.A0s;
        if (inspirationBirthdayModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationBirthdayModel.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1L);
        parcel.writeString(this.A1M);
        C18P.A0x(parcel, this.A0v);
        C18P.A10(parcel, this.A1N);
        C4GG c4ggA0a = C18P.A0a(parcel, this.A0w);
        while (c4ggA0a.hasNext()) {
            ((ComposerMedia) c4ggA0a.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1O);
        C18P.A10(parcel, this.A1P);
        C18P.A0x(parcel, this.A0Y);
        C18P.A0x(parcel, this.A0W);
        C18P.A10(parcel, this.A1Q);
        parcel.writeInt(this.A00);
        C18P.A0x(parcel, this.A0H);
        C18P.A0x(parcel, this.A0I);
        parcel.writeInt(this.A20 ? 1 : 0);
        parcel.writeInt(this.A21 ? 1 : 0);
        parcel.writeInt(this.A22 ? 1 : 0);
        parcel.writeInt(this.A23 ? 1 : 0);
        C18P.A0w(parcel, this.A0Z, i);
        DownloadRemoteMediaInUEGModel downloadRemoteMediaInUEGModel = this.A0M;
        if (downloadRemoteMediaInUEGModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            downloadRemoteMediaInUEGModel.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0i, i);
        C18P.A0w(parcel, this.A0a, i);
        parcel.writeInt(this.A24 ? 1 : 0);
        parcel.writeInt(this.A25 ? 1 : 0);
        parcel.writeString(this.A1R);
        C18P.A0w(parcel, this.A0b, i);
        EventsInspirationConfiguration eventsInspirationConfiguration = this.A0D;
        if (eventsInspirationConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            eventsInspirationConfiguration.writeToParcel(parcel, i);
        }
        FacecastConfiguration facecastConfiguration = this.A0X;
        if (facecastConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            facecastConfiguration.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0c, i);
        parcel.writeInt(this.A26 ? 1 : 0);
        GoodwillInspirationComposerLoggingParams goodwillInspirationComposerLoggingParams = this.A0E;
        if (goodwillInspirationComposerLoggingParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            goodwillInspirationComposerLoggingParams.writeToParcel(parcel, i);
        }
        parcel.writeString(this.A1S);
        C18P.A10(parcel, this.A1T);
        parcel.writeInt(this.A27 ? 1 : 0);
        C18P.A0w(parcel, this.A0C, i);
        C4GG c4ggA0a2 = C18P.A0a(parcel, this.A0x);
        while (c4ggA0a2.hasNext()) {
            AbstractC50866Og1.A19(parcel, c4ggA0a2, i);
        }
        ImmutableList immutableList = this.A0y;
        if (immutableList == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA16 = ECK.A16(parcel, immutableList);
            while (c4ggA16.hasNext()) {
                ((InspirationRemixableVideoAssetMetaData) c4ggA16.next()).writeToParcel(parcel, i);
            }
        }
        parcel.writeInt(this.A01);
        C18P.A10(parcel, this.A1U);
        parcel.writeString(this.A1V);
        C18P.A0w(parcel, this.A0d, i);
        C4GG c4ggA0a3 = C18P.A0a(parcel, this.A0z);
        while (c4ggA0a3.hasNext()) {
            ((InspirationEffect) c4ggA0a3.next()).writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A0K);
        C18P.A0x(parcel, this.A0N);
        C18P.A10(parcel, this.A1W);
        C4GG c4ggA0a4 = C18P.A0a(parcel, this.A10);
        while (c4ggA0a4.hasNext()) {
            AbstractC50866Og1.A19(parcel, c4ggA0a4, i);
        }
        C18P.A10(parcel, this.A1X);
        C18P.A0y(parcel, this.A1A);
        parcel.writeInt(this.A02);
        InspirationVideoEditingData inspirationVideoEditingData = this.A0Q;
        if (inspirationVideoEditingData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationVideoEditingData.writeToParcel(parcel, i);
        }
        InspirationRemixData inspirationRemixData = this.A0J;
        if (inspirationRemixData == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationRemixData.writeToParcel(parcel, i);
        }
        AbstractC44815L6u.A0x(parcel, this.A0F);
        AbstractC44815L6u.A0x(parcel, this.A0G);
        InspirationInitialTextToolTextParams inspirationInitialTextToolTextParams = this.A0T;
        if (inspirationInitialTextToolTextParams == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationInitialTextToolTextParams.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0e, i);
        C18P.A0w(parcel, this.A0f, i);
        ImmutableList immutableList2 = this.A11;
        if (immutableList2 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA162 = ECK.A16(parcel, immutableList2);
            while (c4ggA162.hasNext()) {
                AbstractC93734aB.A1J(parcel, (EnumC52187Pes) c4ggA162.next());
            }
        }
        C18P.A0w(parcel, this.A0j, i);
        InspirationMultiCaptureState inspirationMultiCaptureState = this.A0O;
        if (inspirationMultiCaptureState == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationMultiCaptureState.writeToParcel(parcel, i);
        }
        C18P.A0y(parcel, this.A1B);
        C18P.A0w(parcel, this.A0l, i);
        InspirationPostAction inspirationPostAction = this.A0P;
        if (inspirationPostAction == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationPostAction.writeToParcel(parcel, i);
        }
        ImmutableList immutableList3 = this.A12;
        if (immutableList3 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA163 = ECK.A16(parcel, immutableList3);
            while (c4ggA163.hasNext()) {
                AbstractC93734aB.A1J(parcel, (EnumC52209Pfy) c4ggA163.next());
            }
        }
        C18P.A0w(parcel, this.A0o, i);
        ImmutableList immutableList4 = this.A13;
        if (immutableList4 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA164 = ECK.A16(parcel, immutableList4);
            while (c4ggA164.hasNext()) {
                ((InspirationVideoTemplate) c4ggA164.next()).writeToParcel(parcel, i);
            }
        }
        InspirationVideoTemplate inspirationVideoTemplate = this.A0R;
        if (inspirationVideoTemplate == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationVideoTemplate.writeToParcel(parcel, i);
        }
        AbstractC50866Og1.A13(parcel, this.A19);
        C18P.A0x(parcel, this.A0g);
        parcel.writeInt(this.A28 ? 1 : 0);
        parcel.writeInt(this.A29 ? 1 : 0);
        parcel.writeInt(this.A2A ? 1 : 0);
        parcel.writeInt(this.A2B ? 1 : 0);
        parcel.writeInt(this.A2C ? 1 : 0);
        parcel.writeInt(this.A2D ? 1 : 0);
        parcel.writeInt(this.A2E ? 1 : 0);
        parcel.writeInt(this.A2F ? 1 : 0);
        parcel.writeInt(this.A2G ? 1 : 0);
        parcel.writeInt(this.A2H ? 1 : 0);
        parcel.writeInt(this.A2I ? 1 : 0);
        parcel.writeInt(this.A2J ? 1 : 0);
        parcel.writeInt(this.A2K ? 1 : 0);
        parcel.writeInt(this.A2L ? 1 : 0);
        parcel.writeInt(this.A2M ? 1 : 0);
        parcel.writeInt(this.A2N ? 1 : 0);
        parcel.writeInt(this.A2O ? 1 : 0);
        parcel.writeInt(this.A2P ? 1 : 0);
        parcel.writeInt(this.A2Q ? 1 : 0);
        parcel.writeInt(this.A2R ? 1 : 0);
        parcel.writeInt(this.A2S ? 1 : 0);
        parcel.writeInt(this.A2T ? 1 : 0);
        parcel.writeInt(this.A2U ? 1 : 0);
        parcel.writeInt(this.A2V ? 1 : 0);
        parcel.writeInt(this.A2W ? 1 : 0);
        parcel.writeInt(this.A2X ? 1 : 0);
        parcel.writeInt(this.A2Y ? 1 : 0);
        parcel.writeInt(this.A2Z ? 1 : 0);
        parcel.writeInt(this.A2a ? 1 : 0);
        parcel.writeInt(this.A2b ? 1 : 0);
        parcel.writeInt(this.A2c ? 1 : 0);
        parcel.writeInt(this.A2d ? 1 : 0);
        parcel.writeInt(this.A2e ? 1 : 0);
        parcel.writeInt(this.A2f ? 1 : 0);
        parcel.writeInt(this.A2g ? 1 : 0);
        parcel.writeInt(this.A2h ? 1 : 0);
        parcel.writeInt(this.A2i ? 1 : 0);
        parcel.writeInt(this.A2j ? 1 : 0);
        parcel.writeInt(this.A2k ? 1 : 0);
        parcel.writeInt(this.A2l ? 1 : 0);
        parcel.writeInt(this.A2m ? 1 : 0);
        parcel.writeInt(this.A2n ? 1 : 0);
        parcel.writeInt(this.A2o ? 1 : 0);
        parcel.writeInt(this.A2p ? 1 : 0);
        parcel.writeInt(this.A2q ? 1 : 0);
        parcel.writeInt(this.A2r ? 1 : 0);
        parcel.writeInt(this.A2s ? 1 : 0);
        parcel.writeInt(this.A2t ? 1 : 0);
        parcel.writeInt(this.A2u ? 1 : 0);
        parcel.writeInt(this.A2v ? 1 : 0);
        parcel.writeInt(this.A2w ? 1 : 0);
        parcel.writeInt(this.A2x ? 1 : 0);
        parcel.writeInt(this.A2y ? 1 : 0);
        parcel.writeInt(this.A2z ? 1 : 0);
        parcel.writeInt(this.A30 ? 1 : 0);
        parcel.writeInt(this.A31 ? 1 : 0);
        parcel.writeInt(this.A32 ? 1 : 0);
        parcel.writeInt(this.A33 ? 1 : 0);
        parcel.writeInt(this.A34 ? 1 : 0);
        parcel.writeInt(this.A35 ? 1 : 0);
        parcel.writeInt(this.A36 ? 1 : 0);
        parcel.writeInt(this.A37 ? 1 : 0);
        parcel.writeLong(this.A05);
        C18P.A0z(parcel, this.A1D);
        C18P.A10(parcel, this.A1Y);
        C18P.A10(parcel, this.A1Z);
        parcel.writeLong(this.A06);
        parcel.writeLong(this.A07);
        parcel.writeLong(this.A08);
        C18P.A0y(parcel, this.A1C);
        C18P.A0w(parcel, this.A0p, i);
        ImmutableList immutableList5 = this.A14;
        if (immutableList5 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA165 = ECK.A16(parcel, immutableList5);
            while (c4ggA165.hasNext()) {
                C18O.A0z(parcel, c4ggA165);
            }
        }
        C18P.A10(parcel, this.A1a);
        C18P.A0w(parcel, this.A0k, i);
        C18P.A0x(parcel, this.A0V);
        C18P.A10(parcel, this.A1b);
        C18P.A10(parcel, this.A1c);
        PlatformCameraShareConfiguration platformCameraShareConfiguration = this.A0u;
        if (platformCameraShareConfiguration == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            platformCameraShareConfiguration.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1d);
        C18P.A10(parcel, this.A1e);
        C4GG c4ggA0a5 = C18P.A0a(parcel, this.A15);
        while (c4ggA0a5.hasNext()) {
            ((InspirationEffect) c4ggA0a5.next()).writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1f);
        C4GG c4ggA0Y = ECJ.A0Y(parcel, this.A18);
        while (c4ggA0Y.hasNext()) {
            AbstractC44814L6t.A16(parcel, (Number) ECL.A0B(parcel, c4ggA0Y));
        }
        parcel.writeInt(this.A03);
        C18P.A0w(parcel, this.A0q, i);
        SuggestionModel suggestionModel = this.A0A;
        if (suggestionModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            suggestionModel.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1g);
        C18P.A10(parcel, this.A1h);
        C18P.A10(parcel, this.A1i);
        C18P.A10(parcel, this.A1j);
        ImmutableList immutableList6 = this.A16;
        if (immutableList6 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA166 = ECK.A16(parcel, immutableList6);
            while (c4ggA166.hasNext()) {
                ((RemoteAutoCreatedReelMediaItem) c4ggA166.next()).writeToParcel(parcel, i);
            }
        }
        ImmutableList immutableList7 = this.A17;
        if (immutableList7 == null) {
            parcel.writeInt(0);
        } else {
            C4GG c4ggA167 = ECK.A16(parcel, immutableList7);
            while (c4ggA167.hasNext()) {
                C18O.A0z(parcel, c4ggA167);
            }
        }
        ReshareToStoryMetadata reshareToStoryMetadata = this.A0U;
        if (reshareToStoryMetadata == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            reshareToStoryMetadata.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1k);
        C18P.A10(parcel, this.A1l);
        C18P.A10(parcel, this.A1m);
        C18P.A10(parcel, this.A1n);
        parcel.writeInt(this.A04);
        parcel.writeInt(this.A38 ? 1 : 0);
        parcel.writeInt(this.A39 ? 1 : 0);
        parcel.writeInt(this.A3A ? 1 : 0);
        parcel.writeInt(this.A3B ? 1 : 0);
        parcel.writeInt(this.A3C ? 1 : 0);
        parcel.writeInt(this.A3D ? 1 : 0);
        parcel.writeInt(this.A3E ? 1 : 0);
        parcel.writeInt(this.A3F ? 1 : 0);
        parcel.writeInt(this.A3G ? 1 : 0);
        parcel.writeInt(this.A3H ? 1 : 0);
        parcel.writeInt(this.A3I ? 1 : 0);
        parcel.writeInt(this.A3J ? 1 : 0);
        parcel.writeInt(this.A3K ? 1 : 0);
        parcel.writeInt(this.A3L ? 1 : 0);
        parcel.writeInt(this.A3M ? 1 : 0);
        parcel.writeInt(this.A3N ? 1 : 0);
        parcel.writeInt(this.A3O ? 1 : 0);
        parcel.writeInt(this.A3P ? 1 : 0);
        parcel.writeInt(this.A3Q ? 1 : 0);
        parcel.writeInt(this.A3R ? 1 : 0);
        parcel.writeInt(this.A3S ? 1 : 0);
        parcel.writeInt(this.A3T ? 1 : 0);
        parcel.writeInt(this.A3U ? 1 : 0);
        parcel.writeInt(this.A3V ? 1 : 0);
        parcel.writeInt(this.A3W ? 1 : 0);
        parcel.writeInt(this.A3X ? 1 : 0);
        parcel.writeInt(this.A3Y ? 1 : 0);
        parcel.writeInt(this.A3Z ? 1 : 0);
        parcel.writeInt(this.A3a ? 1 : 0);
        parcel.writeInt(this.A3b ? 1 : 0);
        parcel.writeInt(this.A3c ? 1 : 0);
        parcel.writeInt(this.A3d ? 1 : 0);
        parcel.writeInt(this.A3e ? 1 : 0);
        parcel.writeInt(this.A3f ? 1 : 0);
        parcel.writeInt(this.A3g ? 1 : 0);
        parcel.writeInt(this.A3h ? 1 : 0);
        parcel.writeInt(this.A3i ? 1 : 0);
        parcel.writeInt(this.A3j ? 1 : 0);
        C18P.A0x(parcel, this.A0L);
        parcel.writeInt(this.A3k ? 1 : 0);
        parcel.writeInt(this.A3l ? 1 : 0);
        C18P.A0w(parcel, this.A0m, i);
        C18P.A0x(parcel, this.A0n);
        C18P.A10(parcel, this.A1o);
        SuggestionComponentModel suggestionComponentModel = this.A0S;
        if (suggestionComponentModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            suggestionComponentModel.writeToParcel(parcel, i);
        }
        C18P.A0x(parcel, this.A0h);
        C18P.A10(parcel, this.A1p);
        C18P.A10(parcel, this.A1q);
        parcel.writeInt(this.A3m ? 1 : 0);
        InspirationThenAndNowModel inspirationThenAndNowModel = this.A0t;
        if (inspirationThenAndNowModel == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            inspirationThenAndNowModel.writeToParcel(parcel, i);
        }
        C18P.A0w(parcel, this.A0r, i);
        TryItSurfaceContext tryItSurfaceContext = this.A0B;
        if (tryItSurfaceContext == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            tryItSurfaceContext.writeToParcel(parcel, i);
        }
        C18P.A10(parcel, this.A1r);
        parcel.writeInt(this.A3n ? 1 : 0);
        C18P.A10(parcel, this.A1s);
        C18P.A10(parcel, this.A1t);
        parcel.writeInt(this.A3o ? 1 : 0);
        Iterator itA0v = AbstractC93754aD.A0v(parcel, this.A1u);
        while (itA0v.hasNext()) {
            C18O.A0z(parcel, itA0v);
        }
    }
}
