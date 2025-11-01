package com.facebook.quicklog.reliability;

import com.facebook.quicklog.PointEditor;
import p000X.C18N;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C31181Ro;

/* loaded from: classes2.dex */
public final class UserFlowJSI {
    public static final C31181Ro Companion = new C31181Ro();
    public final UserFlowLogger userFlowLogger;

    public UserFlowJSI(UserFlowLogger userFlowLogger) {
        C24750yX.A0G(userFlowLogger, 1);
        this.userFlowLogger = userFlowLogger;
    }

    public static final int extractInstanceId(long j) {
        return C18N.A02(j);
    }

    public final void userFlowAddAnnotation(int i, int i2, String str, String str2) {
        this.userFlowLogger.flowAnnotate(this.userFlowLogger.generateFlowId(i, i2), str, str2);
    }

    public final void userFlowEndCancel(int i, int i2, String str) {
        this.userFlowLogger.flowEndCancel(this.userFlowLogger.generateFlowId(i, i2), str);
    }

    public final void userFlowEndFail(int i, int i2, String str, String str2) {
        this.userFlowLogger.flowEndFail(this.userFlowLogger.generateFlowId(i, i2), str, str2);
    }

    public final void userFlowEndSuccess(int i, int i2) {
        this.userFlowLogger.flowEndSuccess(this.userFlowLogger.generateFlowId(i, i2));
    }

    public final int userFlowGetNextInstanceKey(int i) {
        return C18N.A02(this.userFlowLogger.generateNewFlowId(i));
    }

    public final void userFlowMarkPoint(int i, int i2, String str) {
        this.userFlowLogger.flowMarkPoint(this.userFlowLogger.generateFlowId(i, i2), str);
    }

    public final PointEditor userFlowPointEditor(int i, int i2, String str) {
        PointEditor pointEditorMarkPointWithEditor = this.userFlowLogger.markPointWithEditor(this.userFlowLogger.generateFlowId(i, i2), str);
        C24750yX.A0C(pointEditorMarkPointWithEditor);
        return pointEditorMarkPointWithEditor;
    }

    public final void userFlowStart(int i, int i2, String str, boolean z) {
        C24750yX.A0G(str, 2);
        C18O.A1I(this.userFlowLogger, str, this.userFlowLogger.generateFlowId(i, i2), z);
    }

    public final void userFlowStartIfNotOngoing(int i, int i2, String str, boolean z) {
        C24750yX.A0G(str, 2);
        this.userFlowLogger.flowStartIfNotOngoing(this.userFlowLogger.generateFlowId(i, i2), new UserFlowConfig(str, z));
    }

    public final void userFlowAddAnnotation(int i, int i2, String str, boolean z) {
        this.userFlowLogger.flowAnnotate(this.userFlowLogger.generateFlowId(i, i2), str, z);
    }
}
