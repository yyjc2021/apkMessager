package p000X;

import android.app.Application;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestEffect;
import com.facebook.endtoend.EndToEnd;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.parody.ParodyRepository;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.avatar.avatardetail.repository.AvatarDetailConfigRepository;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager;
import com.facebook.messaging.cuckoo.apimanager.CuckooApiManager$fetchThirdPartyContact$2;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.encryptedbackups.passkey.devoptions.EbPasskeyDeveloperViewData;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeyRestoreApi;
import com.facebook.messaging.encryptedbackups.passkey.vdapi.EbPasskeySetupApi;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModGenerateImageService;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.presence.note.p096ui.consumption.reactions.NotePromptResponseReactionsManager;
import com.facebook.presence.note.p096ui.consumption.reactions.NotesReactionsManager;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmF */
/* loaded from: classes6.dex */
public final class C29053DmF extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1473$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final String A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29053DmF(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1473$t = i;
        this.A02 = obj;
        this.A03 = str;
        this.A01 = obj2;
    }

    public static C22610AoU A00(Object obj, String str, C29053DmF c29053DmF, int i) {
        C22610AoU c22610AoU = new C22610AoU(str, obj, i);
        c29053DmF.A00 = 1;
        return c22610AoU;
    }

    public static C29053DmF A01(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C29053DmF(obj, obj2, str, interfaceC09350Kg, i);
    }

    public static InterfaceC12090Wz A02(Object obj, C29053DmF c29053DmF) {
        C0AX.A01(obj);
        return (InterfaceC12090Wz) c29053DmF.A01;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        String str;
        int i;
        Object obj4;
        String str2;
        Object obj5;
        int i2;
        Object obj6;
        String str3;
        int i3;
        Object obj7;
        Object obj8;
        String str4;
        int i4;
        Object obj9;
        String str5;
        int i5;
        switch (this.f1473$t) {
            case 0:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 0;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 1:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 1;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 2:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 2;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 3:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 3;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 4:
                obj9 = this.A02;
                str5 = this.A03;
                i5 = 4;
                return new C29053DmF(obj9, str5, interfaceC09350Kg, i5);
            case 5:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 5;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 6:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 6;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 7:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 7;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 8:
                obj6 = this.A02;
                str3 = this.A03;
                i3 = 8;
                C29053DmF c29053DmF = new C29053DmF(obj6, str3, interfaceC09350Kg, i3);
                c29053DmF.A01 = obj;
                return c29053DmF;
            case 9:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 9;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 10:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 10;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 11:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 11;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 12:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 12;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 13:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 13;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 14:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 14;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 15:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 15;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 16:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 16;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 17:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 17;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 18:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 18;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 19:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 19;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 20:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 20;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 21:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 21;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 22:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 22;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 23:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 23;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 24:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 24;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 25:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 25;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 26:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 26;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 27:
                obj6 = this.A02;
                str3 = this.A03;
                i3 = 27;
                C29053DmF c29053DmF2 = new C29053DmF(obj6, str3, interfaceC09350Kg, i3);
                c29053DmF2.A01 = obj;
                return c29053DmF2;
            case 28:
                obj6 = this.A02;
                str3 = this.A03;
                i3 = 28;
                C29053DmF c29053DmF22 = new C29053DmF(obj6, str3, interfaceC09350Kg, i3);
                c29053DmF22.A01 = obj;
                return c29053DmF22;
            case 29:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 29;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 30:
                obj7 = this.A01;
                obj8 = this.A02;
                str4 = this.A03;
                i4 = 30;
                return A01(obj8, obj7, str4, interfaceC09350Kg, i4);
            case 31:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 31;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 32:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 32;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 33;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 34:
                return A01(this.A02, this.A01, this.A03, interfaceC09350Kg, 34);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 35;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 36:
                String str6 = this.A03;
                return A01(this.A02, this.A01, str6, interfaceC09350Kg, 36);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 37;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 38;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj9 = this.A02;
                str5 = this.A03;
                i5 = 39;
                return new C29053DmF(obj9, str5, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj9 = this.A02;
                str5 = this.A03;
                i5 = 40;
                return new C29053DmF(obj9, str5, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj6 = this.A02;
                str3 = this.A03;
                i3 = 41;
                C29053DmF c29053DmF222 = new C29053DmF(obj6, str3, interfaceC09350Kg, i3);
                c29053DmF222.A01 = obj;
                return c29053DmF222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 42;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 43;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 44:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 44;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 45:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 45;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 46:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 46;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case 47:
                obj2 = this.A02;
                obj3 = this.A01;
                str = this.A03;
                i = 47;
                return A01(obj2, obj3, str, interfaceC09350Kg, i);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj4 = this.A02;
                str2 = this.A03;
                obj5 = this.A01;
                i2 = 48;
                return A01(obj4, obj5, str2, interfaceC09350Kg, i2);
            default:
                obj9 = this.A02;
                str5 = this.A03;
                i5 = 49;
                return new C29053DmF(obj9, str5, interfaceC09350Kg, i5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29053DmF) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1190:0x0bf4, code lost:
    
        if (r5.collect(r1, r25) == r2) goto L1191;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1068:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:1107:0x09f8  */
    /* JADX WARN: Removed duplicated region for block: B:1139:0x0ae0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1183:0x0bd2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1191:0x0bf6 A[PHI: r2
      0x0bf6: PHI (r2v47 X.0AY) = (r2v45 X.0AY), (r2v48 X.0AY) binds: [B:1190:0x0bf4, B:1182:0x0bd0] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1381:0x0eaf  */
    /* JADX WARN: Removed duplicated region for block: B:768:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:919:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:921:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:932:0x0503 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:941:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:943:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x0591 A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v31, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v30, types: [androidx.lifecycle.ViewModel] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        C0AY c0ay;
        Object objA02;
        ArrayList arrayListA0u;
        C0AY c0ay2;
        Object objA022;
        String str;
        C23331B4a c23331B4a;
        C27561Cxa c27561Cxa;
        C27564Cxf c27564Cxf;
        AbstractC63672uT abstractC63672uT;
        InterfaceC43091uq interfaceC43091uq;
        Object bvx;
        C27564Cxf c27564Cxf2;
        AbstractC63672uT abstractC63672uT2;
        InterfaceC43091uq interfaceC43091uq2;
        Object bvx2;
        C0WC c0wc;
        Object objA00;
        Object value;
        C23103AxA c23103AxA;
        ImagineGeneratedMedia imagineGeneratedMedia;
        JGU jgu;
        Object objA0A = obj;
        try {
            switch (this.f1473$t) {
                case 0:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    C22447Aln c22447Aln = (C22447Aln) this.A02;
                    Object obj2 = this.A01;
                    String str2 = this.A03;
                    boolean z = false;
                    if (c22447Aln.A05.Ac4(2324154005279955305L) && C22447Aln.A00(c22447Aln)) {
                        C22I c22iA07 = AbstractC067307s.A00(c22447Aln.A02).A07();
                        try {
                            c22iA07.A01.await();
                        } catch (InterruptedException unused) {
                        }
                        Boolean bool = (Boolean) c22iA07.A00;
                        if (bool != null && bool.booleanValue()) {
                            z = true;
                        }
                    }
                    boolean zA00 = C22447Aln.A00(c22447Aln);
                    if (z || zA00) {
                        byte[] bytes = str2.getBytes(AnonymousClass062.A05);
                        C24750yX.A0C(bytes);
                        C068708h c068708hA00 = AbstractC067307s.A00(c22447Aln.A02);
                        C28350DVt c28350DVt = new C28350DVt(bytes);
                        COF cof = COF.A02;
                        C27992DHo.A00(z ? c068708hA00.A08(c28350DVt, cof) : c068708hA00.A09(c28350DVt, cof, ""), obj2, c22447Aln, 6);
                    }
                    return C0Es.A00;
                case 1:
                    c0ay2 = C0AY.A02;
                    int i = this.A00;
                    if (i != 0) {
                        if (i != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    C23099Ax6 c23099Ax6 = (C23099Ax6) this.A02;
                    CWw cWw = c23099Ax6.A03;
                    Context contextA08 = AbstractC22353AkE.A08(c23099Ax6.A00);
                    String str3 = this.A03;
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) this.A01;
                    C18P.A1I(str3, lifecycleOwner);
                    C07290Ad c07290AdA02 = AbstractC07350Aj.A02(new BTC(), AbstractC22356AkH.A13(lifecycleOwner), new C07400Ar(new C29030Dls(cWw, contextA08, str3, null, 0, true)), C07320Ag.A01);
                    C22390Akq c22390Akq = new C22390Akq(c23099Ax6, null, 18);
                    this.A00 = 1;
                    objA022 = C0B1.A00(this, c22390Akq, c07290AdA02);
                    if (objA022 == c0ay2) {
                        return c0ay2;
                    }
                    return C0Es.A00;
                case 2:
                    c0ay2 = C0AY.A02;
                    int i2 = this.A00;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    C23100Ax7 c23100Ax7 = (C23100Ax7) this.A02;
                    C27490Cvz c27490Cvz = c23100Ax7.A04;
                    C29012Dl3 c29012Dl3 = new C29012Dl3(c23100Ax7, this.A01, this.A03, null, 0);
                    this.A00 = 1;
                    objA022 = c27490Cvz.A00(C0Es.A00, this, c29012Dl3);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 3:
                    c0ay2 = C0AY.A02;
                    int i3 = this.A00;
                    if (i3 != 0) {
                        if (i3 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    C23085Awq c23085Awq = (C23085Awq) this.A02;
                    CWw cWw2 = c23085Awq.A03;
                    Context contextA082 = AbstractC22353AkE.A08(c23085Awq.A00);
                    String str4 = this.A03;
                    LifecycleOwner lifecycleOwner2 = (LifecycleOwner) this.A01;
                    C18P.A1I(str4, lifecycleOwner2);
                    C07290Ad c07290AdA022 = AbstractC07350Aj.A02(new BTC(), AbstractC22356AkH.A13(lifecycleOwner2), new C07400Ar(new C29030Dls(cWw2, contextA082, str4, null, 0, false)), C07320Ag.A01);
                    C22390Akq c22390Akq2 = new C22390Akq(c23085Awq, null, 28);
                    this.A00 = 1;
                    objA022 = C0B1.A00(this, c22390Akq2, c07290AdA022);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 4:
                    C0AY c0ay3 = C0AY.A02;
                    int i4 = this.A00;
                    if (i4 == 0) {
                        C0AX.A01(objA0A);
                        C23103AxA c23103AxA2 = (C23103AxA) this.A02;
                        ParodyRepository parodyRepository = c23103AxA2.A03;
                        Application application = c23103AxA2.A00;
                        AbstractC22353AkE.A17(application);
                        FbUserSession fbUserSession = c23103AxA2.A01;
                        String str5 = this.A03;
                        parodyRepository.A02(fbUserSession, str5, C29967E3i.A00(c23103AxA2, 27));
                        AbstractC22353AkE.A17(application);
                        this.A01 = c23103AxA2;
                        this.A00 = 1;
                        objA0A = parodyRepository.A01(fbUserSession, str5, this);
                        c23103AxA = c23103AxA2;
                        if (objA0A == c0ay3) {
                            return c0ay3;
                        }
                    } else {
                        if (i4 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        ?? r7 = (ViewModel) this.A01;
                        C0AX.A01(objA0A);
                        c23103AxA = r7;
                    }
                    C29038Dm0.A00(objA0A, c23103AxA, ViewModelKt.getViewModelScope(c23103AxA), 11);
                    return C0Es.A00;
                case 5:
                    C0AY c0ay4 = C0AY.A02;
                    int i5 = this.A00;
                    if (i5 == 0) {
                        C0AX.A01(objA0A);
                        AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A02;
                        C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                        Context contextA00 = AiBotCreationViewModel.A00(aiBotCreationViewModel);
                        String str6 = this.A03;
                        this.A00 = 1;
                        objA0A = c26186CWx.A02.A0D(contextA00, c26186CWx.A00, str6, this);
                        if (objA0A == c0ay4) {
                            return c0ay4;
                        }
                    } else {
                        if (i5 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    }
                    C23954BSr c23954BSr = (C23954BSr) objA0A;
                    List list = (List) c23954BSr.A04;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C23962BSz.A00(arrayListA1R, it);
                    }
                    C0WC c0wc2 = ((AiBotCreationViewModel) this.A02).A0H;
                    do {
                        value = c0wc2.getValue();
                    } while (!c0wc2.AH4(value, new BTD(arrayListA1R, ((BTD) value).A00, c23954BSr.A00, 1, c23954BSr.A01)));
                    return C0Es.A00;
                case 6:
                    c0ay2 = C0AY.A02;
                    int i6 = this.A00;
                    if (i6 == 0) {
                        C0AX.A01(objA0A);
                        AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) this.A02;
                        C26186CWx c26186CWx2 = aiBotCreationViewModel2.A08;
                        Context contextA002 = AiBotCreationViewModel.A00(aiBotCreationViewModel2);
                        LifecycleOwner lifecycleOwner3 = (LifecycleOwner) this.A01;
                        String str7 = this.A03;
                        String str8 = aiBotCreationViewModel2.A0B;
                        this.A00 = 1;
                        C26747Ciu c26747Ciu = new C26747Ciu(c26186CWx2);
                        AbstractC22352AkD.A1W(c26186CWx2.A03, null, new C23936BRn(null, null, null, null, null, null, C17700kr.A00, true));
                        objA0A = AbstractC07350Aj.A02(new C23935BRm(null, 63, true), AbstractC22356AkH.A13(lifecycleOwner3), new C07400Ar(new C29032Dlu(c26186CWx2, contextA002, c26747Ciu, str7, str8, (InterfaceC09350Kg) null, 0)), C07320Ag.A01);
                    } else {
                        if (i6 != 1) {
                            if (i6 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA0A);
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0A);
                    }
                    C29038Dm0 c29038Dm0 = new C29038Dm0(this.A02, null, 23);
                    this.A00 = 2;
                    objA022 = C0B1.A00(this, c29038Dm0, (InterfaceC17500kW) objA0A);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 7:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    C0WC c0wc3 = ((C23108AxF) this.A02).A09;
                    BTS bts = (BTS) c0wc3.getValue();
                    BSX bsx = null;
                    BSX bsx2 = bts != null ? (BSX) bts.A01 : null;
                    List list2 = (List) this.A01;
                    String str9 = this.A03;
                    Iterator it2 = list2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            ?? next = it2.next();
                            if (C24750yX.areEqual(((BSX) next).A07, str9)) {
                                bsx = next;
                            }
                        }
                    }
                    BSX bsx3 = bsx;
                    if (bsx2 != null) {
                        if (C24750yX.areEqual(bsx2.A03, bsx3 != null ? bsx3.A03 : null)) {
                            if (C24750yX.areEqual(bsx2.A04, bsx3 != null ? bsx3.A04 : null)) {
                                if (C24750yX.areEqual(bsx2.A05, bsx3 != null ? bsx3.A05 : null)) {
                                    if (C24750yX.areEqual(bsx2.A01, bsx3 != null ? bsx3.A01 : null)) {
                                        if (C24750yX.areEqual(bsx2.A02, bsx3 != null ? bsx3.A02 : null)) {
                                            if (!C24750yX.areEqual(bsx2.A00, bsx3 != null ? bsx3.A00 : null)) {
                                                bsx2 = bsx3;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    AbstractC22356AkH.A1U(c0wc3, new BTS(bsx2, (List) this.A01));
                    return C0Es.A00;
                case 8:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    C4D0 c4d0 = (C4D0) this.A01;
                    Object obj3 = this.A02;
                    C22550AnU.A0D(obj3, this.A03, c4d0, 16);
                    C29037Dlz.A01(obj3, c4d0, 39);
                    return C0Es.A00;
                case 9:
                    C0AY c0ay5 = C0AY.A02;
                    int i7 = this.A00;
                    if (i7 == 0) {
                        C0AX.A01(objA0A);
                        C23086Awr c23086Awr = (C23086Awr) this.A02;
                        CSA csa = (CSA) C273418w.A0D(c23086Awr.A01);
                        AbstractC22353AkE.A17(c23086Awr.A00);
                        String str10 = this.A03;
                        this.A00 = 1;
                        objA0A = csa.A01.A01(csa.A00, str10, this);
                        if (objA0A == c0ay5) {
                            return c0ay5;
                        }
                    } else {
                        if (i7 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    }
                    C23957BSu c23957BSu = (C23957BSu) objA0A;
                    C0WC c0wc4 = ((C23086Awr) this.A02).A03;
                    do {
                    } while (!c0wc4.AH4(c0wc4.getValue(), new C23957BSu(c23957BSu.A02, c23957BSu.A00, c23957BSu.A03, 1, c23957BSu.A01, c23957BSu.A05, c23957BSu.A04)));
                    return C0Es.A00;
                case 10:
                    c0ay = C0AY.A02;
                    int i8 = this.A00;
                    if (i8 != 0) {
                        if (i8 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return obj;
                    }
                    C0AX.A01(objA0A);
                    AvatarDetailConfigRepository avatarDetailConfigRepository = (AvatarDetailConfigRepository) this.A02;
                    String str11 = this.A03;
                    C24750yX.A0F(str11);
                    List list3 = (List) this.A01;
                    this.A00 = 1;
                    objA02 = AvatarDetailConfigRepository.A00(avatarDetailConfigRepository, str11, list3, this);
                    return objA02 == c0ay ? objA02 : c0ay;
                case 11:
                    c0ay = C0AY.A02;
                    int i9 = this.A00;
                    if (i9 != 0) {
                        if (i9 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return obj;
                    }
                    C0AX.A01(objA0A);
                    AvatarDetailConfigRepository avatarDetailConfigRepository2 = (AvatarDetailConfigRepository) this.A02;
                    C24750yX.A0F(this.A03);
                    List list4 = (List) this.A01;
                    this.A00 = 1;
                    objA02 = AvatarDetailConfigRepository.A02(avatarDetailConfigRepository2, list4, this);
                    if (objA02 == c0ay) {
                    }
                    break;
                case 12:
                    c0ay2 = C0AY.A02;
                    int i10 = this.A00;
                    if (i10 != 0) {
                        if (i10 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    C170157x8 c170157x8 = (C170157x8) this.A02;
                    CX7 cx7 = (CX7) C273418w.A0D(c170157x8.A03);
                    String str12 = this.A03;
                    C24750yX.A0G(str12, 0);
                    C0WF c0wf = cx7.A02;
                    C187218rP c187218rP = new C187218rP(this.A01, c170157x8, 1);
                    this.A00 = 1;
                    objA022 = c0wf.collect(new C22610AoU(str12, c187218rP, 16), this);
                    if (objA022 != c0ay2) {
                        objA022 = C0Es.A00;
                    }
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 13:
                    c0ay2 = C0AY.A02;
                    int i11 = this.A00;
                    if (i11 == 0) {
                        C0AX.A01(objA0A);
                        InteropAppRepository interopAppRepository = ((C23142Axt) this.A02).A03;
                        BR7 br7 = ((BVH) this.A01).A00;
                        String str13 = this.A03;
                        this.A00 = 1;
                        objA0A = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new CuckooApiManager$fetchThirdPartyContact$2((CuckooApiManager) C273418w.A0D(interopAppRepository.A01), str13, null, br7.A00, false));
                        if (objA0A == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3 && i11 != 4) {
                                    throw AnonymousClass001.A0N();
                                }
                                C0AX.A01(objA0A);
                                return C0Es.A00;
                            }
                            C0AX.A01(objA0A);
                            c0wc = ((C23142Axt) this.A02).A06;
                            objA00 = C28091DLl.A00;
                            this.A00 = 3;
                            objA022 = c0wc.emit(objA00, this);
                            if (objA022 == c0ay2) {
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0A);
                    }
                    boolean zA1U = AnonymousClass001.A1U(objA0A);
                    C23142Axt c23142Axt = (C23142Axt) this.A02;
                    if (!zA1U) {
                        c0wc = c23142Axt.A07;
                        BVH bvh = (BVH) this.A01;
                        objA00 = BVH.A00(bvh.A00, C0RG.A01, bvh.A02, false);
                        this.A00 = 4;
                        objA022 = c0wc.emit(objA00, this);
                        if (objA022 == c0ay2) {
                        }
                        return C0Es.A00;
                    }
                    List list5 = c23142Axt.A05;
                    String str14 = this.A03;
                    String str15 = ((BVH) this.A01).A00.A02;
                    String strA0b = AbstractC10760Rg.A0b(str15, str14, ':');
                    C1CP c1cpA0g = AbstractC22352AkD.A0g();
                    c1cpA0g.A04(strA0b);
                    c1cpA0g.A0v = str14;
                    c1cpA0g.A1N = str15;
                    list5.add(new User(c1cpA0g));
                    C0WC c0wc5 = c23142Axt.A07;
                    BR7 br72 = ((BVH) this.A01).A00;
                    int i12 = br72.A00;
                    String str16 = br72.A02;
                    String str17 = br72.A01;
                    boolean z2 = br72.A03;
                    C24750yX.A0G(str16, 1);
                    C24750yX.A0G(str17, 2);
                    BVG bvg = new BVG(new BR7(str16, str17, i12, z2), C18N.A0d(list5));
                    this.A00 = 2;
                    if (c0wc5.emit(bvg, this) == c0ay2) {
                        return c0ay2;
                    }
                    c0wc = ((C23142Axt) this.A02).A06;
                    objA00 = C28091DLl.A00;
                    this.A00 = 3;
                    objA022 = c0wc.emit(objA00, this);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 14:
                    c0ay = C0AY.A02;
                    int i13 = this.A00;
                    if (i13 == 0) {
                        InterfaceC12090Wz interfaceC12090WzA02 = A02(objA0A, this);
                        C22610AoU c22610AoU = new C22610AoU(this.A03, this.A02, 1);
                        this.A00 = 1;
                        break;
                    } else {
                        if (i13 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    }
                    throw AbstractC22352AkD.A0t();
                case 15:
                    C0AY c0ay6 = C0AY.A02;
                    int i14 = this.A00;
                    if (i14 != 0) {
                        if (i14 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 2), this) == c0ay6) {
                        return c0ay6;
                    }
                    throw AbstractC22352AkD.A0t();
                case 16:
                    C0AY c0ay7 = C0AY.A02;
                    int i15 = this.A00;
                    if (i15 != 0) {
                        if (i15 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 3), this) == c0ay7) {
                        return c0ay7;
                    }
                    throw AbstractC22352AkD.A0t();
                case 17:
                    C0AY c0ay8 = C0AY.A02;
                    int i16 = this.A00;
                    if (i16 != 0) {
                        if (i16 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 4), this) == c0ay8) {
                        return c0ay8;
                    }
                    throw AbstractC22352AkD.A0t();
                case 18:
                    C0AY c0ay9 = C0AY.A02;
                    int i17 = this.A00;
                    if (i17 != 0) {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 5), this) == c0ay9) {
                        return c0ay9;
                    }
                    throw AbstractC22352AkD.A0t();
                case 19:
                    C0AY c0ay10 = C0AY.A02;
                    int i18 = this.A00;
                    if (i18 != 0) {
                        if (i18 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 6), this) == c0ay10) {
                        return c0ay10;
                    }
                    throw AbstractC22352AkD.A0t();
                case 20:
                    C0AY c0ay11 = C0AY.A02;
                    int i19 = this.A00;
                    if (i19 != 0) {
                        if (i19 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 7), this) == c0ay11) {
                        return c0ay11;
                    }
                    throw AbstractC22352AkD.A0t();
                case 21:
                    C0AY c0ay12 = C0AY.A02;
                    int i20 = this.A00;
                    if (i20 != 0) {
                        if (i20 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 8), this) == c0ay12) {
                        return c0ay12;
                    }
                    throw AbstractC22352AkD.A0t();
                case 22:
                    C0AY c0ay13 = C0AY.A02;
                    int i21 = this.A00;
                    if (i21 != 0) {
                        if (i21 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 9), this) == c0ay13) {
                        return c0ay13;
                    }
                    throw AbstractC22352AkD.A0t();
                case 23:
                    C0AY c0ay14 = C0AY.A02;
                    int i22 = this.A00;
                    if (i22 != 0) {
                        if (i22 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 10), this) == c0ay14) {
                        return c0ay14;
                    }
                    throw AbstractC22352AkD.A0t();
                case 24:
                    C0AY c0ay15 = C0AY.A02;
                    int i23 = this.A00;
                    if (i23 != 0) {
                        if (i23 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 11), this) == c0ay15) {
                        return c0ay15;
                    }
                    throw AbstractC22352AkD.A0t();
                case 25:
                    C0AY c0ay16 = C0AY.A02;
                    int i24 = this.A00;
                    if (i24 != 0) {
                        if (i24 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 12), this) == c0ay16) {
                        return c0ay16;
                    }
                    throw AbstractC22352AkD.A0t();
                case 26:
                    C0AY c0ay17 = C0AY.A02;
                    int i25 = this.A00;
                    if (i25 != 0) {
                        if (i25 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 13), this) == c0ay17) {
                        return c0ay17;
                    }
                    throw AbstractC22352AkD.A0t();
                case 27:
                    c0ay2 = C0AY.A02;
                    int i26 = this.A00;
                    if (i26 == 0) {
                        C0AX.A01(objA0A);
                        c27564Cxf2 = (C27564Cxf) this.A01;
                        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(((EbPasskeyDeveloperViewData) this.A02).A06);
                        this.A01 = c27564Cxf2;
                        this.A00 = 1;
                        objA0A = AbstractC26395Ccl.A00(userFlowLoggerA0O, 231353317);
                    } else {
                        if (i26 != 1) {
                            if (i26 == 2) {
                                C0AX.A01(objA0A);
                                EbPasskeySetupApi ebPasskeySetupApi = (EbPasskeySetupApi) C273418w.A0D(((EbPasskeyDeveloperViewData) this.A02).A04);
                                String str18 = this.A03;
                                this.A00 = 3;
                                objA0A = ebPasskeySetupApi.A07((C27583Cy1) objA0A, str18, this);
                                if (objA0A == c0ay2) {
                                    return c0ay2;
                                }
                                abstractC63672uT2 = (AbstractC63672uT) objA0A;
                                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData = (EbPasskeyDeveloperViewData) this.A02;
                                if (abstractC63672uT2 instanceof C22X) {
                                }
                                objA022 = interfaceC43091uq2.Cuo(bvx2, this);
                                if (objA022 == c0ay2) {
                                }
                                return C0Es.A00;
                            }
                            if (i26 == 3) {
                                C0AX.A01(objA0A);
                                abstractC63672uT2 = (AbstractC63672uT) objA0A;
                                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData2 = (EbPasskeyDeveloperViewData) this.A02;
                                if (abstractC63672uT2 instanceof C22X) {
                                    interfaceC43091uq2 = ebPasskeyDeveloperViewData2.A07;
                                    bvx2 = C28113DMl.A00;
                                    this.A00 = 4;
                                } else {
                                    if (!(abstractC63672uT2 instanceof C22W)) {
                                        throw C18N.A16();
                                    }
                                    Object obj4 = ((C22W) abstractC63672uT2).A00;
                                    interfaceC43091uq2 = ebPasskeyDeveloperViewData2.A07;
                                    bvx2 = new BVX(AnonymousClass001.A0X(obj4), 2);
                                    this.A00 = 5;
                                }
                                objA022 = interfaceC43091uq2.Cuo(bvx2, this);
                                if (objA022 == c0ay2) {
                                }
                                return C0Es.A00;
                            }
                            C0AX.A01(objA0A);
                            return C0Es.A00;
                        }
                        c27564Cxf2 = (C27564Cxf) this.A01;
                        C0AX.A01(objA0A);
                    }
                    this.A01 = null;
                    this.A00 = 2;
                    objA0A = c27564Cxf2.A00((AbstractC27424Cur) objA0A, this);
                    if (objA0A == c0ay2) {
                        return c0ay2;
                    }
                    EbPasskeySetupApi ebPasskeySetupApi2 = (EbPasskeySetupApi) C273418w.A0D(((EbPasskeyDeveloperViewData) this.A02).A04);
                    String str182 = this.A03;
                    this.A00 = 3;
                    objA0A = ebPasskeySetupApi2.A07((C27583Cy1) objA0A, str182, this);
                    if (objA0A == c0ay2) {
                    }
                    abstractC63672uT2 = (AbstractC63672uT) objA0A;
                    EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData22 = (EbPasskeyDeveloperViewData) this.A02;
                    if (abstractC63672uT2 instanceof C22X) {
                    }
                    objA022 = interfaceC43091uq2.Cuo(bvx2, this);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 28:
                    c0ay2 = C0AY.A02;
                    int i27 = this.A00;
                    if (i27 == 0) {
                        C0AX.A01(objA0A);
                        c27564Cxf = (C27564Cxf) this.A01;
                        UserFlowLogger userFlowLoggerA0O2 = AbstractC93744aC.A0O(((EbPasskeyDeveloperViewData) this.A02).A06);
                        this.A01 = c27564Cxf;
                        this.A00 = 1;
                        objA0A = AbstractC26395Ccl.A00(userFlowLoggerA0O2, 231351825);
                    } else {
                        if (i27 != 1) {
                            if (i27 == 2) {
                                C0AX.A01(objA0A);
                                EbPasskeyRestoreApi ebPasskeyRestoreApi = (EbPasskeyRestoreApi) C273418w.A0D(((EbPasskeyDeveloperViewData) this.A02).A03);
                                String str19 = this.A03;
                                this.A00 = 3;
                                objA0A = ebPasskeyRestoreApi.A07((C27583Cy1) objA0A, str19, this);
                                if (objA0A == c0ay2) {
                                    return c0ay2;
                                }
                                abstractC63672uT = (AbstractC63672uT) objA0A;
                                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData3 = (EbPasskeyDeveloperViewData) this.A02;
                                if (abstractC63672uT instanceof C22X) {
                                }
                                objA022 = interfaceC43091uq.Cuo(bvx, this);
                                if (objA022 == c0ay2) {
                                }
                                return C0Es.A00;
                            }
                            if (i27 == 3) {
                                C0AX.A01(objA0A);
                                abstractC63672uT = (AbstractC63672uT) objA0A;
                                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData32 = (EbPasskeyDeveloperViewData) this.A02;
                                if (abstractC63672uT instanceof C22X) {
                                    interfaceC43091uq = ebPasskeyDeveloperViewData32.A07;
                                    bvx = C28112DMk.A00;
                                    this.A00 = 4;
                                } else {
                                    if (!(abstractC63672uT instanceof C22W)) {
                                        throw C18N.A16();
                                    }
                                    Object obj5 = ((C22W) abstractC63672uT).A00;
                                    interfaceC43091uq = ebPasskeyDeveloperViewData32.A07;
                                    bvx = new BVX(AnonymousClass001.A0X(obj5), 1);
                                    this.A00 = 5;
                                }
                                objA022 = interfaceC43091uq.Cuo(bvx, this);
                                if (objA022 == c0ay2) {
                                }
                                return C0Es.A00;
                            }
                            C0AX.A01(objA0A);
                            return C0Es.A00;
                        }
                        c27564Cxf = (C27564Cxf) this.A01;
                        C0AX.A01(objA0A);
                    }
                    this.A01 = null;
                    this.A00 = 2;
                    objA0A = c27564Cxf.A00((AbstractC27424Cur) objA0A, this);
                    if (objA0A == c0ay2) {
                        return c0ay2;
                    }
                    EbPasskeyRestoreApi ebPasskeyRestoreApi2 = (EbPasskeyRestoreApi) C273418w.A0D(((EbPasskeyDeveloperViewData) this.A02).A03);
                    String str192 = this.A03;
                    this.A00 = 3;
                    objA0A = ebPasskeyRestoreApi2.A07((C27583Cy1) objA0A, str192, this);
                    if (objA0A == c0ay2) {
                    }
                    abstractC63672uT = (AbstractC63672uT) objA0A;
                    EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData322 = (EbPasskeyDeveloperViewData) this.A02;
                    if (abstractC63672uT instanceof C22X) {
                    }
                    objA022 = interfaceC43091uq.Cuo(bvx, this);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 29:
                    C0AY c0ay18 = C0AY.A02;
                    int i28 = this.A00;
                    if (i28 != 0) {
                        if (i28 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    } else if (A02(objA0A, this).collect(A00(this.A02, this.A03, this, 14), this) == c0ay18) {
                        return c0ay18;
                    }
                    throw AbstractC22352AkD.A0t();
                case 30:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    C46107LqW c46107LqW = (C46107LqW) this.A01;
                    if (c46107LqW != null && c46107LqW.A02) {
                        CV4 cv4 = (CV4) this.A02;
                        String str20 = this.A03;
                        Object obj6 = c46107LqW.A00;
                        cv4.A02 = C18N.A17(str20, obj6);
                        C27450CvJ c27450CvJ = cv4.A01;
                        if (c27450CvJ != null) {
                            c27450CvJ.A00(str20, ((Number) obj6).doubleValue());
                        }
                        ((Number) ((C46107LqW) this.A01).A00).doubleValue();
                    }
                    return C0Es.A00;
                case 31:
                    c0ay2 = C0AY.A02;
                    int i29 = this.A00;
                    if (i29 != 0) {
                        if (i29 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    Context context = (Context) this.A02;
                    Uri uriA00 = AbstractC27673Czi.A00(context, AbstractC93734aB.A0F(this.A03), (FbUserSession) this.A01);
                    if (uriA00 != null) {
                        AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
                        C22380Akg c22380Akg = new C22380Akg(context, uriA00, (InterfaceC09350Kg) null, 1);
                        this.A00 = 1;
                        objA022 = AbstractC42681u7.A00(this, abstractC63382trA14, c22380Akg);
                        if (objA022 == c0ay2) {
                        }
                    }
                    return C0Es.A00;
                case 32:
                    c0ay2 = C0AY.A02;
                    int i30 = this.A00;
                    if (i30 == 0) {
                        C0AX.A01(objA0A);
                        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) this.A02;
                        MagicModGenerateImageService magicModGenerateImageService = (MagicModGenerateImageService) C273418w.A0D(magicModBackdropFragmentViewModel.A06);
                        Context context2 = (Context) this.A01;
                        FbUserSession fbUserSession2 = magicModBackdropFragmentViewModel.A01;
                        String str21 = this.A03;
                        boolean zA1W = C18O.A1W(magicModBackdropFragmentViewModel.A0I, C0RG.A01);
                        C24750yX.A0G(str21, 1);
                        Integer num = zA1W ? C0RG.A0N : C0RG.A0C;
                        C4f c4f = new C4f();
                        ((CRN) c4f).A00 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4f.A00 = str21;
                        c4f.A01 = zA1W;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A00 = 1;
                        objA0A = magicModGenerateImageService.A04(context2, fbUserSession2, c4f, this);
                        if (objA0A == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i30 != 1) {
                            if (i30 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA0A);
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0A);
                    }
                    AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                    C22380Akg c22380Akg2 = new C22380Akg(objA0A, this.A02, (InterfaceC09350Kg) null, 11);
                    this.A00 = 2;
                    objA022 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg2);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    try {
                        return (ThreadSummary) ((C5Q4) C273418w.A0D(((AdvancedCryptoThreadOpener) this.A02).A03)).A08((ImmutableSet) this.A01, this.A03).get();
                    } catch (Exception e) {
                        if (EndToEnd.A05()) {
                            C273418w.A0C(((AdvancedCryptoThreadOpener) this.A02).A05).markerEnd(60503831, (short) 3);
                        }
                        throw new RuntimeException(AbstractC165597oP.A00(316), e);
                    }
                case 34:
                    c0ay2 = C0AY.A02;
                    int i31 = this.A00;
                    if (i31 != 0) {
                        if (i31 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    C46107LqW c46107LqWA00 = ((CYC) AbstractC22353AkE.A0u(this.A01, 83268)).A00(this.A03);
                    AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                    C22380Akg c22380Akg3 = new C22380Akg(this.A02, c46107LqWA00, (InterfaceC09350Kg) null, 29);
                    this.A00 = 1;
                    objA022 = AbstractC42681u7.A00(this, abstractC63382trA002, c22380Akg3);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    c0ay2 = C0AY.A02;
                    int i32 = this.A00;
                    if (i32 != 0) {
                        if (i32 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    C4MP c4mp = (C4MP) C273418w.A0D(((C23083Awo) this.A02).A03);
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                    AbstractC272018e.A0F(c4mp);
                    C24750yX.A0G(anonymousClass473, 1);
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(anonymousClass473, 82735);
                    AbstractC272018e.A0D();
                    String str22 = this.A03;
                    C24750yX.A0G(str22, 0);
                    C22479AmJ c22479AmJA00 = ((CX5) c29931LmA0L.get()).A00(C24750yX.A07(str22), C17700kr.A00);
                    C28968Djm c28968Djm = C28968Djm.A00;
                    this.A00 = 1;
                    objA022 = c22479AmJA00.collect(c28968Djm, this);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 36:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    List listA04 = AbstractC22352AkD.A0y(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(this.A03, 0);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj7 : listA04) {
                        if (!AbstractC18130li.A0Q((String) obj7)) {
                            arrayListA0t.add(obj7);
                        }
                    }
                    FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                    C273418w c273418w = (C273418w) this.A02;
                    ArrayList arrayListA1R2 = AnonymousClass177.A1R(arrayListA0t);
                    Iterator it3 = arrayListA0t.iterator();
                    while (it3.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it3);
                        C273418w.A0G(c273418w);
                        builderA0x.add((Object) C209879yi.A00(fbUserSession3, AbstractC93744aC.A0r(strA0h)));
                        arrayListA1R2.add(builderA0x);
                    }
                    return builderA0x.build();
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    G2d g2d = (G2d) this.A02;
                    C140926iV c140926iV = (C140926iV) C273418w.A0D(g2d.A02);
                    FbUserSession fbUserSession4 = (FbUserSession) this.A01;
                    Context context3 = g2d.A00;
                    C24750yX.A0C(context3);
                    c140926iV.A0L(context3, AbstractC93734aB.A0F(this.A03), fbUserSession4, EnumC93794aH.A1V);
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    C0AY c0ay19 = C0AY.A02;
                    int i33 = this.A00;
                    if (i33 == 0) {
                        C0AX.A01(objA0A);
                        C52645Pqr c52645Pqr = (C52645Pqr) this.A02;
                        C27532Cwo c27532Cwo = (C27532Cwo) C273418w.A0D(c52645Pqr.A01);
                        String str23 = c52645Pqr.A04;
                        if (str23 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        InterfaceC22254Aia interfaceC22254Aia = c52645Pqr.A02;
                        FbUserSession fbUserSession5 = c52645Pqr.A00;
                        this.A00 = 1;
                        objA0A = c27532Cwo.A00(fbUserSession5, interfaceC22254Aia, str23, this);
                        if (objA0A == c0ay19) {
                            return c0ay19;
                        }
                    } else {
                        if (i33 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    }
                    R30 r30 = new R30((C52645Pqr) this.A02);
                    C26103CRw c26103CRw = new C26103CRw();
                    c26103CRw.A01 = r30;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ARRequestAsset aRRequestAsset = ((ARRequestEffect) objA0A).A00;
                    c26103CRw.A00 = aRRequestAsset;
                    E9D e9d = (E9D) this.A01;
                    String str24 = this.A03;
                    AnonymousClass066.A00(aRRequestAsset);
                    c26103CRw.A01.AdX(new Ni2(c26103CRw, e9d, str24));
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    C0AY c0ay20 = C0AY.A02;
                    int i34 = this.A00;
                    if (i34 == 0) {
                        C0AX.A01(objA0A);
                        C4MP c4mp2 = (C4MP) AbstractC272018e.A05(628);
                        c27561Cxa = (C27561Cxa) this.A02;
                        FbUserSession fbUserSession6 = c27561Cxa.A03;
                        Context context4 = c27561Cxa.A00;
                        AbstractC272018e.A0F(c4mp2);
                        C24750yX.A0H(fbUserSession6, 1, context4);
                        NotePromptResponseReactionsManager notePromptResponseReactionsManager = new NotePromptResponseReactionsManager();
                        notePromptResponseReactionsManager.A01 = fbUserSession6;
                        notePromptResponseReactionsManager.A00 = context4;
                        notePromptResponseReactionsManager.A02 = C273318u.A00(83131);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        String str25 = this.A03;
                        this.A01 = c27561Cxa;
                        this.A00 = 1;
                        objA0A = notePromptResponseReactionsManager.A00(str25, this);
                        if (objA0A == c0ay20) {
                            return c0ay20;
                        }
                    } else {
                        if (i34 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        c27561Cxa = (C27561Cxa) this.A01;
                        C0AX.A01(objA0A);
                    }
                    c27561Cxa.A0D = AbstractC22355AkG.A0x(objA0A);
                    ((C27561Cxa) this.A02).A0G.invoke();
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    C0AY c0ay21 = C0AY.A02;
                    int i35 = this.A00;
                    if (i35 == 0) {
                        C0AX.A01(objA0A);
                        c23331B4a = (C23331B4a) this.A02;
                        NotesReactionsManager notesReactionsManager = (NotesReactionsManager) C18N.A0q(c23331B4a.A0H);
                        String str26 = this.A03;
                        this.A01 = c23331B4a;
                        this.A00 = 1;
                        objA0A = notesReactionsManager.A00(str26, this);
                        if (objA0A == c0ay21) {
                            return c0ay21;
                        }
                    } else {
                        if (i35 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        c23331B4a = (C23331B4a) this.A01;
                        C0AX.A01(objA0A);
                    }
                    c23331B4a.A08 = (List) objA0A;
                    C23331B4a.A02((C23331B4a) this.A02);
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    AbstractC42681u7.A02(null, null, new C29053DmF(this.A02, this.A03, null, 40), (C4D0) this.A01, 3);
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    C26125CSw c26125CSw = (C26125CSw) this.A02;
                    String str27 = this.A03;
                    C27187CqI c27187CqI = (C27187CqI) ((BSM) this.A01).A01;
                    AbstractC89994Hs abstractC89994Hs = (AbstractC89994Hs) c26125CSw.A01.getValue();
                    if (c27187CqI == null) {
                        abstractC89994Hs.remove(str27);
                    } else {
                        OutputStream outputStreamWrite = abstractC89994Hs.write(str27);
                        try {
                            C37991kY c37991kYA00 = C37991kY.A00();
                            C2L6 c2l6A0H = c37991kYA00.A0H();
                            c2l6A0H.A0r("bloksVersionId", c27187CqI.A01);
                            C77173i9 c77173i9 = new C77173i9(c2l6A0H._nodeFactory);
                            c2l6A0H._children.put("promotions", c77173i9);
                            C4GG c4ggA0e = C18N.A0e(c27187CqI.A00);
                            while (c4ggA0e.hasNext()) {
                                InterfaceC165287ng interfaceC165287ng = ((C119195jf) c4ggA0e.next()).A00.A00;
                                if (interfaceC165287ng != null) {
                                    c77173i9._children.add(new C83183tR(interfaceC165287ng));
                                }
                            }
                            c37991kYA00.A0Y(outputStreamWrite, c2l6A0H);
                            if (outputStreamWrite != null) {
                                outputStreamWrite.close();
                            }
                        } finally {
                        }
                    }
                    long j = ((BSM) this.A01).A00;
                    C24750yX.A0G(str27, 0);
                    String strA0Z = AbstractC10760Rg.A0Z(str27, "/lastFetchTime");
                    C2SU c2su = ((C52232Tc) c26125CSw.A01.getValue()).A00;
                    Long lValueOf = Long.valueOf(j);
                    C18O.A1K(strA0Z, 0, lValueOf);
                    c2su.A00.Cvs(lValueOf, strA0Z, "metadata");
                    return C0Es.A00;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    C0AY c0ay22 = C0AY.A02;
                    int i36 = this.A00;
                    if (i36 == 0) {
                        C0AX.A01(objA0A);
                        C27258CrW c27258CrW = (C27258CrW) this.A02;
                        AbstractC89774Gq abstractC89774Gq = (AbstractC89774Gq) this.A01;
                        C24750yX.A0G(abstractC89774Gq, 0);
                        String strA03 = C24750yX.A03(AbstractC93734aB.A0F(((C54652c6) abstractC89774Gq).A00.A02));
                        String str28 = this.A03;
                        this.A00 = 1;
                        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                        objA0A = AbstractC42681u7.A00(this, C8RU.A01, new C29041Dm3(c27258CrW, str28, strA03, null));
                        if (objA0A == c0ay22) {
                            return c0ay22;
                        }
                    } else {
                        if (i36 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    }
                    File file = (File) objA0A;
                    C27258CrW c27258CrW2 = (C27258CrW) this.A02;
                    if (file != null) {
                        String str29 = this.A03;
                        byte[] bArr = new byte[1024];
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            for (int i37 = fileInputStream.read(bArr); i37 != -1; i37 = fileInputStream.read(bArr)) {
                                messageDigest.update(bArr, 0, i37);
                            }
                            fileInputStream.close();
                            byte[] bArrDigest = messageDigest.digest();
                            C24750yX.A0C(bArrDigest);
                            String strA06 = AbstractC061004r.A06(E26.A00, bArrDigest);
                            switch (str29.hashCode()) {
                                case -912013378:
                                    if (str29.equals("Meta_AI_PF1")) {
                                        str = "06293e75c27b09c921d23ac3f6c413c3654fb3915dec9683b91360bb46b28410";
                                        break;
                                    } else {
                                        str = null;
                                        break;
                                    }
                                case -912013377:
                                    if (str29.equals("Meta_AI_PF2")) {
                                        str = "fa5c09887f7476a84cb31fcb157fa94593d70bc97d11e45dbd292587d45d6d15";
                                        break;
                                    }
                                    break;
                                case -912013376:
                                    if (str29.equals("Meta_AI_PF3")) {
                                        str = "c80424f0bb94475d6ddef0deac0dfb354ed28355bf312699d6d32dfc073bf265";
                                        break;
                                    }
                                    break;
                                case -912013375:
                                    if (str29.equals("Meta_AI_PF4")) {
                                        str = "c92578e7018d66de985526ac05629ebe957e7cff6add3af5ef3dc4dab4f380d1";
                                        break;
                                    }
                                    break;
                                case -912013374:
                                    if (str29.equals("Meta_AI_PF5")) {
                                        str = "95a0f59acb3565f5cff1cab395d3844b9508ef09e40f32c968b60065b961eb19";
                                        break;
                                    }
                                    break;
                                case -912011175:
                                    if (str29.equals("Meta_AI_S03")) {
                                        str = "c2e9b6b0ebb292d8bebe4a4b6aa2106b1e628271732da9b9cf6e1e0d8d201470";
                                        break;
                                    }
                                    break;
                                case -912011170:
                                    if (str29.equals("Meta_AI_S08")) {
                                        str = "8104f0138ce11c9a20656e0a9ddadddc72b14fc072ff2c006dce744b85844f8e";
                                        break;
                                    }
                                    break;
                                case -912011169:
                                    if (str29.equals("Meta_AI_S09")) {
                                        str = "cf6cd89375fceb877bab2270327ab7ccf78951dccf4eb0bf246ff12c9b41bd4e";
                                        break;
                                    }
                                    break;
                                case -912011147:
                                    if (str29.equals("Meta_AI_S10")) {
                                        str = "7b377d85b7e3233099011a4fe06b4a070e47411a8fd761857797fb20dd45d2db";
                                        break;
                                    }
                                    break;
                                case -912011146:
                                    if (str29.equals("Meta_AI_S11")) {
                                        str = "d8c91d6722a248a637a908bc49b67ba51b7310742510a6f011d64a775edc2ca3";
                                        break;
                                    }
                                    break;
                            }
                            if (C24750yX.areEqual(strA06, str)) {
                                try {
                                    MediaPlayer mediaPlayer = c27258CrW2.A01;
                                    if (mediaPlayer.isPlaying()) {
                                        mediaPlayer.stop();
                                        mediaPlayer.reset();
                                    }
                                    mediaPlayer.setDataSource(file.getCanonicalPath());
                                    mediaPlayer.prepare();
                                    mediaPlayer.setOnCompletionListener(new DDO(c27258CrW2, 2));
                                    mediaPlayer.setOnErrorListener(new DDP(c27258CrW2, 3));
                                    mediaPlayer.start();
                                } catch (Exception unused2) {
                                    c27258CrW2.A02.A00();
                                    c27258CrW2.A01.reset();
                                }
                            } else {
                                c27258CrW2.A02.A00();
                            }
                        } finally {
                        }
                    }
                    return C0Es.A00;
                case 44:
                    if (this.A00 != 0) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0A);
                    C27600CyN c27600CyN = ((MetaAiRsysSdkRealTimeSession) this.A02).A04;
                    String str30 = this.A03;
                    Object obj8 = this.A01;
                    C24750yX.A0G(str30, 0);
                    C22481AmL c22481AmL = new C22481AmL(str30, obj8, 35);
                    InterfaceC186928qq interfaceC186928qq = c27600CyN.A02;
                    if (interfaceC186928qq != null) {
                        c22481AmL.invoke(interfaceC186928qq);
                    } else {
                        C27600CyN.A00(C78333kU.A00, c27600CyN, c22481AmL, "SendInput called before call object is available. Caching the action to execute later");
                    }
                    return C0Es.A00;
                case 45:
                    c0ay2 = C0AY.A02;
                    int i38 = this.A00;
                    if (i38 != 0) {
                        if (i38 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    C23154Ay6 c23154Ay6 = (C23154Ay6) this.A02;
                    long j2 = C23154Ay6.A0k;
                    InterfaceC12030Wt interfaceC12030Wt = c23154Ay6.A0T;
                    String str31 = this.A03;
                    List list6 = (List) this.A01;
                    C24750yX.A0G(str31, 1);
                    C28549Dcd c28549Dcd = new C28549Dcd();
                    c28549Dcd.A00 = str31;
                    c28549Dcd.A01 = list6;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = 1;
                    objA022 = interfaceC12030Wt.emit(c28549Dcd, this);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 46:
                    c0ay2 = C0AY.A02;
                    int i39 = this.A00;
                    if (i39 == 0) {
                        C0AX.A01(objA0A);
                        C23154Ay6 c23154Ay62 = (C23154Ay6) this.A02;
                        long j3 = C23154Ay6.A0k;
                        C26092CRl c26092CRl = c23154Ay62.A0D;
                        List list7 = (List) this.A01;
                        String str32 = this.A03;
                        this.A00 = 1;
                        objA0A = c26092CRl.A00.A00(str32, list7, this, 1);
                        if (objA0A == c0ay2) {
                            return c0ay2;
                        }
                    } else {
                        if (i39 != 1) {
                            if (i39 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA0A);
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0A);
                    }
                    AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                    AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
                    C36497HVq c36497HVq = new C36497HVq(objA0A, this.A02, (InterfaceC09350Kg) null, 41);
                    this.A00 = 2;
                    objA022 = AbstractC42681u7.A00(this, abstractC75223cg, c36497HVq);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case 47:
                    c0ay2 = C0AY.A02;
                    int i40 = this.A00;
                    if (i40 != 0) {
                        if (i40 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA0A);
                    CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) this.A02;
                    canvasCreationViewModel.A0D.invoke(C24750yX.A07(this.A01));
                    ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
                    String str33 = ((C40966JZv) this.A01).A03;
                    String str34 = this.A03;
                    this.A00 = 1;
                    objA022 = imagineCanvasDataRepository.A03.A02(str33, str34, this);
                    if (objA022 == c0ay2) {
                    }
                    return C0Es.A00;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    C0AY c0ay23 = C0AY.A02;
                    int i41 = this.A00;
                    int i42 = 0;
                    if (i41 == 0) {
                        C0AX.A01(objA0A);
                        ArrayList arrayListA0u2 = AnonymousClass001.A0u(2);
                        int i43 = 0;
                        do {
                            arrayListA0u2.add(EditSuggestionResponse.Loading.A00);
                            i43++;
                        } while (i43 < 2);
                        ImagineEditRepository imagineEditRepository = (ImagineEditRepository) this.A02;
                        String str35 = this.A03;
                        ImagineEditRepository.A03(imagineEditRepository, str35, arrayListA0u2);
                        ImagineNetworkService imagineNetworkService = imagineEditRepository.A05;
                        MediaEditE2eeParams mediaEditE2eeParams = (MediaEditE2eeParams) this.A01;
                        this.A00 = 1;
                        objA0A = imagineNetworkService.A0A(mediaEditE2eeParams, str35, this);
                        if (objA0A == c0ay23) {
                            return c0ay23;
                        }
                    } else {
                        if (i41 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0A);
                    }
                    JGU jgu2 = (JGU) objA0A;
                    if (jgu2 instanceof C25860CHg) {
                        Iterable iterable = (Iterable) ((C25860CHg) jgu2).A00;
                        ArrayList arrayListA1R3 = AnonymousClass177.A1R(iterable);
                        Iterator it4 = iterable.iterator();
                        while (it4.hasNext()) {
                            String strA0h2 = AnonymousClass001.A0h(it4);
                            C24750yX.A0G(strA0h2, 1);
                            EditSuggestionResponse.Success success = new EditSuggestionResponse.Success();
                            success.A00 = strA0h2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA1R3.add(success);
                        }
                        arrayListA0u = AbstractC12100Xa.A0g(arrayListA1R3);
                    } else {
                        if (!(jgu2 instanceof C39433Iox)) {
                            throw C18N.A16();
                        }
                        arrayListA0u = AnonymousClass001.A0u(2);
                        do {
                            ImagineError imagineError = (ImagineError) ((C39433Iox) jgu2).A00;
                            C24750yX.A0G(imagineError, 1);
                            EditSuggestionResponse.Failure failure = new EditSuggestionResponse.Failure();
                            failure.A00 = imagineError;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0u.add(failure);
                            i42++;
                        } while (i42 < 2);
                    }
                    ImagineEditRepository.A03((ImagineEditRepository) this.A02, this.A03, arrayListA0u);
                    return C0Es.A00;
                default:
                    C0AY c0ay24 = C0AY.A02;
                    int i44 = this.A00;
                    if (i44 == 0) {
                        C0AX.A01(objA0A);
                        InterfaceC880948m interfaceC880948m = ((C37453Hqx) this.A02).A0E;
                        if (interfaceC880948m != null) {
                            this.A00 = 1;
                            if (interfaceC880948m.Bcs(this) == c0ay24) {
                                return c0ay24;
                            }
                        }
                    } else {
                        if (i44 != 1) {
                            if (i44 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            imagineGeneratedMedia = (ImagineGeneratedMedia) this.A01;
                            C0AX.A01(objA0A);
                            jgu = (JGU) objA0A;
                            if (!(jgu instanceof C25860CHg)) {
                                C37453Hqx.A02(new C41763Jn8(C42852KNx.A00, null, (ImagineGeneratedMedia) ((C25860CHg) jgu).A00, imagineGeneratedMedia, this.A03, true), (C37453Hqx) this.A02, null);
                            } else {
                                if (!(jgu instanceof C39433Iox)) {
                                    throw C18N.A16();
                                }
                                C37453Hqx.A04((C37453Hqx) this.A02, (ImagineError) ((C39433Iox) jgu).A00, imagineGeneratedMedia, this.A03);
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0A);
                    }
                    ImagineEditCanvasRepository imagineEditCanvasRepository = ((C37453Hqx) this.A02).A03;
                    C41763Jn8 c41763Jn8A02 = imagineEditCanvasRepository.A02();
                    if (c41763Jn8A02 != null) {
                        imagineGeneratedMedia = c41763Jn8A02.A02;
                        if ((imagineGeneratedMedia != null ? imagineGeneratedMedia.A00 : null) != EnumC39826IvX.A04 ? (imagineGeneratedMedia = c41763Jn8A02.A03) != null : imagineGeneratedMedia != null) {
                            String str36 = this.A03;
                            this.A01 = imagineGeneratedMedia;
                            this.A00 = 2;
                            objA0A = imagineEditCanvasRepository.A03.A04(imagineGeneratedMedia, str36, this);
                            if (objA0A == c0ay24) {
                                return c0ay24;
                            }
                            jgu = (JGU) objA0A;
                            if (!(jgu instanceof C25860CHg)) {
                            }
                        }
                    }
                    return C0Es.A00;
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29053DmF(Object obj, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1473$t = i;
        this.A02 = obj;
        this.A03 = str;
    }
}
