package p000X;

import com.facebook.rsys.cowatch.gen.CowatchAutoplayModel;
import com.facebook.rsys.cowatch.gen.CowatchAutoplaySimpleModel;
import com.facebook.rsys.cowatch.gen.CowatchMediaInfoModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import com.facebook.rsys.state.gen.State;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.KDj */
/* loaded from: classes8.dex */
public final class C42589KDj implements C4BO {

    /* renamed from: $t */
    public final int f2397$t;
    public final Object A00;

    public C42589KDj(Object obj, int i) {
        this.f2397$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4BO
    public String BKa() {
        switch (this.f2397$t) {
            case 0:
                return "ChicletParticipantsPresenter";
            case 1:
                return "MediaSyncAutoPlayRsysPresenter";
            case 2:
                return "MediaSyncPlaybackRsysPresenter";
            case 3:
                return "MediaSyncVideoPlayer";
            case 4:
                return "StableRemoteGridParticipantDataSource";
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x009f  */
    @Override // p000X.C4BO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CFc(AbstractC186988qx abstractC186988qx) {
        JTR jtr;
        int i;
        switch (this.f2397$t) {
            case 0:
                C24750yX.A0G(abstractC186988qx, 0);
                State state = (State) AbstractC186988qx.A04(State.CONVERTER, abstractC186988qx);
                if (state != null && state.callState == 0) {
                    ((C38816IaV) this.A00).A0A = ImmutableList.m410of();
                    break;
                }
                break;
            case 1:
                C24750yX.A0G(abstractC186988qx, 0);
                C38815IaU c38815IaU = (C38815IaU) this.A00;
                CowatchPlayerModel cowatchPlayerModel = (CowatchPlayerModel) AbstractC186988qx.A04(CowatchPlayerModel.CONVERTER, abstractC186988qx);
                CowatchAutoplayModel cowatchAutoplayModel = (CowatchAutoplayModel) AbstractC186988qx.A04(CowatchAutoplayModel.CONVERTER, abstractC186988qx);
                if (cowatchPlayerModel == null || !((i = cowatchPlayerModel.mediaPlaybackState) == 4 || i == 5)) {
                    jtr = new JTR();
                    jtr.A03 = false;
                } else {
                    if (cowatchAutoplayModel != null) {
                        jtr = new JTR();
                        CowatchMediaInfoModel cowatchMediaInfoModel = cowatchAutoplayModel.contentInfo;
                        jtr.A01 = cowatchMediaInfoModel != null ? cowatchMediaInfoModel.thumbnailUrl : null;
                        CowatchAutoplaySimpleModel cowatchAutoplaySimpleModel = cowatchAutoplayModel.autoplay;
                        jtr.A00 = cowatchAutoplaySimpleModel != null ? cowatchAutoplaySimpleModel.previewDurationMs : 7000L;
                        boolean z = true;
                        jtr.A02 = AnonymousClass001.A1P(i, 4);
                        jtr.A03 = true;
                        if (!((C40601pw) C273418w.A0D(c38815IaU.A06)).A05() && !((JYG) C273418w.A0D(c38815IaU.A02)).A07) {
                            z = false;
                        }
                        jtr.A04 = z;
                    }
                }
                C42598KDs c42598KDs = new C42598KDs();
                c42598KDs.A00 = jtr.A00;
                c42598KDs.A01 = jtr.A01;
                c42598KDs.A02 = jtr.A02;
                c42598KDs.A03 = jtr.A03;
                c42598KDs.A04 = jtr.A04;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c38815IaU.A0a(c42598KDs);
                break;
            case 2:
                C24750yX.A0G(abstractC186988qx, 0);
                C38818IaX.A06((C38818IaX) this.A00, abstractC186988qx);
                break;
            case 3:
                C24750yX.A0G(abstractC186988qx, 0);
                if (AbstractC186988qx.A04(CowatchPlayerModel.CONVERTER, abstractC186988qx) == null) {
                    C41723JmT c41723JmT = (C41723JmT) this.A00;
                    c41723JmT.A02(c41723JmT.A01);
                    break;
                }
                break;
            case 4:
                C24750yX.A0G(abstractC186988qx, 0);
                State stateA00 = C8QV.A00(abstractC186988qx);
                int i2 = stateA00.callState;
                C41994JtP c41994JtP = (C41994JtP) this.A00;
                if (i2 != c41994JtP.A00 && i2 == 0) {
                    C189568wO c189568wO = (C189568wO) C273418w.A0D(c41994JtP.A05);
                    C189568wO.A00();
                    c189568wO.A00.clear();
                    c189568wO.A01.clear();
                    c41994JtP.A0B.clear();
                    c41994JtP.A0A.clear();
                }
                c41994JtP.A00 = stateA00.callState;
                break;
        }
    }
}
