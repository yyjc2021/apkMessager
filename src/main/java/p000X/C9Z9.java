package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.constants.MapboxConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.9Z9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9Z9 {
    public static final /* synthetic */ C9Z9[] A00;
    public static final C9Z9 A01;
    public static final C9Z9 A02;
    public static final C9Z9 A03;
    public static final C9Z9 A04;
    public static final C9Z9 A05;
    public static final C9Z9 A06;
    public final int mCppValue;

    static {
        C9Z9[] c9z9Arr = new C9Z9[186];
        C9Z9 c9z9A00 = A00("Dummy", 0);
        A03 = c9z9A00;
        C9Z9 c9z9A002 = A00("AREngine_ForceNoMSAA", 1);
        C9Z9 c9z9A003 = A00("BackgroundProcessor_UseCaptureTime", 2);
        C9Z9 c9z9A004 = A00("Network_Logging", 3);
        C9Z9 c9z9A005 = A00("AREngine_ForcePhase4Audio", 4);
        A01 = c9z9A005;
        C9Z9 c9z9A006 = A00("WorldTracker_ARCoreSupported", 5);
        A05 = c9z9A006;
        C9Z9 c9z9A007 = A00("AsyncLoading_UseAsyncAssetLoaderForDynamicExternalAssets", 6);
        C9Z9 c9z9A008 = A00("FaceTracker_UseNonStaticReferenceFaceShapeLoader", 7);
        C9Z9 c9z9A009 = A00("WorldTracker_EnableUXR", 8);
        C9Z9 c9z9A0010 = A00("Segmentation_Android_Caffe2_Thread_Enabled", 9);
        C9Z9 c9z9A0011 = A00("Platform_Person_Segmentation_Enabled", 10);
        C9Z9 c9z9A0012 = A00("WorldTracker_UseWolfSlamForWarfSlam", 11);
        C9Z9 c9z9A0013 = A00("WorldTracker_UseWorldTrackerV2", 12);
        C9Z9 c9z9A0014 = A00("WorldTracker_EnableTrackingDataInVideoData", 13);
        C9Z9 c9z9A0015 = A00("WorldTracker_PlatformSLAMSupported", 14);
        C9Z9 c9z9A0016 = A00("WorldTracker_EnableHitTestWithDepth", 15);
        A06 = c9z9A0016;
        C9Z9 c9z9A0017 = A00("FaceTracker_UseAsyncModelLoad", 16);
        C9Z9 c9z9A0018 = A00("ExpressionFitting_UseEFDataProvider", 17);
        A04 = c9z9A0018;
        System.arraycopy(new C9Z9[]{c9z9A00, c9z9A002, c9z9A003, c9z9A004, c9z9A005, c9z9A006, c9z9A007, c9z9A008, c9z9A009, c9z9A0010, c9z9A0011, c9z9A0012, c9z9A0013, c9z9A0014, c9z9A0015, c9z9A0016, c9z9A0017, c9z9A0018, A00("ExpressionFitting_UseTimestampSync", 18), A00("WOLFService_ClearAlgorithmsOnServiceReset", 19), A00("Segmentation_UseAsyncModelLoad", 20), A00("AREngine_AsyncDestructionEnabled", 21), A00("AREngine_CosmoRuntimeEnabled", 22), A00("AREngine_JSI_ForceEagerCompilation", 23), A00("AREngine_JSI_UseEmbeddedBytecode", 24), A00("AREngine_JSI_UseHermesHardenedRuntime", 25), A00("AREngine_JSI_registerHermesForProfiling", 26)}, 0, c9z9Arr, 0, 27);
        System.arraycopy(new C9Z9[]{A00("AREngine_AssetEncoding", 27), A00("AREngine_PrefabStorageCache_PreloadRenderData", 28), A00("AREngine_TextureStorageCache_EnablePreload", 29), A00("AREngine_ShaderCodeStorageCache_UseUnifex", 30), A00("AREngine_UseCountedRenderPipelineStatePool", 31), A00("AREngine_ScriptIsolationEnabled", 32), A00("AREngine_UseCaptureBusForInputCapture", 33), A00("AREngine_AutoStartBlocksPreload", 34), A00("AREngine_Stability_Push_UnprovenPath", 35), A00("AREngine_Stability_Lion_Path", 36), A00("AREngine_Stability_Leopard_Path", 37), A00("AREngine_Stability_Rhino_Path", 38), A00("AREngine_Stability_Elephant_Path", 39), A00("AREngine_XOR_EnableXorRendering", 40), A00("AREngine_XOR_EnableXorRendering_ProductionRollout", 41), A00("AREngine_XOR_EnableXorMesh", 42), A00("AREngine_XOR_EnableXorPhase2Mesh", 43), A00("AREngine_XOR_EnableEngineUniformBlock", 44), A00("AREngine_XOR_EnableSceneTreeToEntity", 45), A00("AREngine_XOR_EnableSceneTreeToEntity_ProductionRollout", 46), A00("AREngine_XOR_EnableSceneTreeToEntity_ProductionRollout_BatchB", 47), A00("AREngine_XOR_EnableAudioXorContextProxy", 48), A00("AREngine_ReactiveGraph_ScopedToRootBlocks", 49), A00("AREngine_SkipSimulationByBlockId", 50), A00("AREngine_BVH_PerTriangle_HitTesting", 51), A00("AREngine_BVH_PerTriangle_HitTesting_Skinned_Meshes", 52), A00("AREngine_Use_SandboxedHermesVM", 53)}, 0, c9z9Arr, 27, 27);
        C9Z9 c9z9A0019 = A00("AREngine_Disable_Legacy_Audio_Thread", 54);
        C9Z9 c9z9A0020 = A00("AREngine_ShaderCompression", 55);
        C9Z9 c9z9A0021 = A00("AREngine_RemoveTrimAnimatorFromPlaneSynchronizer", 56);
        C9Z9 c9z9A0022 = A00("AREngine_Sandboxed_Process_FoA", 57);
        C9Z9 c9z9A0023 = A00("AREngine_UseGltfEcosDataModel", 58);
        C9Z9 c9z9A0024 = A00("AREngine_UseStyle2AvatarShaders", 59);
        C9Z9 c9z9A0025 = A00("AREngine_MergeTextExtrusionShapes", 60);
        C9Z9 c9z9A0026 = A00("AREngine_SoftErrorOnExceptions", 61);
        A02 = c9z9A0026;
        System.arraycopy(new C9Z9[]{c9z9A0019, c9z9A0020, c9z9A0021, c9z9A0022, c9z9A0023, c9z9A0024, c9z9A0025, c9z9A0026, A00("FBA_Expose_At_Creation", 62), A00("FBA_Expose_At_Audio_Input_Start", 63), A00("FBA_Expose_At_Platform_Output_Start", 64), A00("FBA_Buffer_Optimization", 65), A00("FBA_State_Machine", 66), A00("FBA_Async_Media_Codec", 67), A00("FBA_Allow_Ar_Audio_Post_Capture", 68), A00("FBA_XplatControlsStartInput", 69), A00("FBA_Audio_Reactive_Effect", 70), A00("FBA_Use48kHz_Sample_Rate", 71), A00("FBA_FBA_Is_Processing_Graph", 72), A00("FBA_PCMFloat", 73), A00("FBA_Stereo", 74), A00("OpenGLES30", 75), A00("AnomalyDetector", 76), A00("AspectRatioFix", 77), A00("TrivialOutputFixForAspectRatioFix", 78), A00("MatchCameraSdkPreviewScalingMode", 79), A00("SyncOnlyCopyToOutput", 80)}, 0, c9z9Arr, 54, 27);
        System.arraycopy(new C9Z9[]{A00("ConfigureBFrames", 81), A00("ExplicitlySetBaseline", 82), A00("GpuTimer", 83), A00("FrameBuffering", 84), A00("AllowMultipleOutputTypesRendering", 85), A00("PreviewFrameController", 86), A00("AsyncMediaCodec", 87), A00("SyncCpuFrames", 88), A00("CrashFromGlThread", 89), A00("UnifiedStackCamera2", 90), A00("CpuFramesSyncForCamera2", 91), A00("UseThreadPriorityForCamera2", 92), A00("OffScreenOutput", 93), A00("CloseCameraOnSwitch", 94), A00("UseOptic2", 95), A00("UseOptic2Priority", 96), A00("UseOptimalRecordSize", 97), A00("MultiWindowSupport", 98), A00("WarmUpRenderManager", 99), A00("MediaPipeline_RenderMonitor", 100), A00("MediaPipeline_UseSharedCopyRenderer", 101), A00("MediaPipeline_UseRendererProvider", 102), A00("MediaPipeline_UseSurfaceHolder", 103), A00("MediaPipeline_UseSingleInputLayout", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1), A00("MediaPipeline_OverrideYuv2RgbCopyShader", 105), A00("MediaPipeline_EnableSyncCpuFramesLifecycle", 106), A00("Optic_NonUIThreadForEventLogging", 107)}, 0, c9z9Arr, 81, 27);
        System.arraycopy(new C9Z9[]{A00("Recorder_Explicitly_Set_Color_Encoding", MinidumpReader.MODULE_FULL_SIZE), A00("VideoCaptureBitrate_Enabled", 109), A00("VideoBitrate_Increase_Saved_Bitrate", 110), A00("SaveCameraSensorRotationToEffectServiceHost", 111), A00("ReducedVideoResolution_Exclude_Unreleased_High_End_Device", 112), A00("VideoRecording_Stage1MuxerStop", 113), A00("VideoRecording_ShortBlockingStart", 114), A00("VideoRecording_EnableMinRecordingDuration", 115), A00("VideoRecording_EnableSafeAudioCodecRelease", 116), A00("VideoRecording_EnableSafeVideoCodecRelease", 117), A00("VideoRecording_ImprovedStateRestoration", 118), A00("VideoRecording_ReturnBufferOnError", 119), A00("VideoRecording_State_StartedOnlyFromStarting", HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), A00("VideoRecording_State_AllowDualState", 121), A00("OC_CaptureHevcVideo", 122), A00("OC_CaptureHevcVideoAllowListed", 123), A00("OC_CaptureHevcVideoGHZClassEnabled", 124), A00("OC_CaptureAV1Video", AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS), A00("OC_CaptureAV1Video_AllowSoftwareEncoder", 126), A00("OC_VideoRecordPerfStats", StringTreeSet.OFFSET_BASE_ENCODING), A00("OC_CaptureAllowMtKHevcHDR", 128), A00("OC_CaptureAllowMtKHevcSDR", 129), A00("OC_CaptureAllowMtkHevcHardware", 130), A00("OC_FirstFrameFromGlOutput", 131), A00("OC_UnsynchronizedGetSurfaceKey", 132), A00("OC_ARVideoRecordingUseFileOnTimeout", 133), A00("OC_ARVideoRecordingUseFileOnMuxerError", 134)}, 0, c9z9Arr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(new C9Z9[]{A00("OC_ARVideoRecordingUseFileOnEncoderError", 135), A00("OC_ARVideoRecordingValidateFileWithMediaExtractor", 136), A00("OC_UseAudioRecordTimestamp", 137), A00("OC_ARVideoRecordingBlockDoubleLatchStop", 138), A00("OC_UseTimestampSynchronizer", 139), A00("OC_UseOriginalBufferTimestampInMuxer", 140), A00("OC_AudioRecordEnableDropInitialBuffers", 141), A00("OC_AudioRecordEnableDropUntilValidInterval", 142), A00("OC_SurfaceWrapper_LoopedImageReaderAcquire", 143), A00("SupportVideoRecordingPrepare", 144), A00("OneCameraArXLogger", 145), A00("WorldTrackerModule_UseUnmodifiedPlatformTrackingState", 146), A00("QueryWidthHeightAlignment", 147), A00("VideoRecording_AudioEncoder_SkipPassingCodecConfigFlagDownstream", 148), A00("Avatars_RecordLog", 149), A00("Avatars_RecordPluginMetrics", MapboxConstants.ANIMATION_DURATION_SHORT), A00("Avatars_DET_UserCalibrationEnabled", 151), A00("Avatars_DET_MouthOcclusionHandlingEnabled", 152), A00("Avatars_HeadOnlyNeckCollapseEnabled", 153), A00("Avatars_CacheBehaviors", 154), A00("Avatars_EnableTrackingWithMemoryAssets", 155), A00("Avatars_RecordPrefetchMetrics", 156), A00("Avatars_DET_HeadPoseEnabled", 157), A00("Avatars_ShaderCacheEnabled", 158), A00("Avatars_EnableCdlEventFramePolling", 159), A00("Avatars_EnableM6Parametrics", 160), A00("Avatars_UseSparseMorphTargets", 161)}, 0, c9z9Arr, 135, 27);
        System.arraycopy(new C9Z9[]{A00("Avatars_EnableHalfBodyCollapse", 162), A00("Avatars_MergeMeshesPerShader", 163), A00("Avatars_EnableBodySolver", 164), A00("Avatars_DisableWaitForEntityStatus", 165), A00("Avatars_DisableHairSimSwitchOff", 166), A00("Avatars_UseEmotesSdk", 167), A00("Zeratul_DET_Enabled", 168), A00("RenderPerJointAnimatedBoundingBoxes_Enabled", 169), A00("TerminateRaycastAtJointBoundingBox_Enabled", 170), A00("Felios_ParallelizeLoadLocalAssets", 171), A00("VideoCall_StreamUseCase_Enabled", 172), A00("NonDefault_StreamUseCase_Enabled", 173), A00("Preview_Video_Stabilization_Enabled", 174), A00("Using_Swiftshader", 175), A00("ShouldUseReducedVideoResolutionFromDeviceSegment", 176), A00("ExpressionTracker_OneRunPerRender", 177), A00("PersonSegmentation_UnsafeLoad", 178), A00("MediaPipeline_Debug_Enabled", 179), A00("AREngine_DeSparkifyReactivePlugin", 180), A00("AREngine_DeSparkifyComponentsInfra", 181), A00("AREngine_DeSparkifyTypeErasurePluginSystem", 182), A00("EnableHDRCapture", 183), A00("ImageScalingFix", 184), A00("AREngine_GetIndexFileOptimization", 185)}, 0, c9z9Arr, 162, 24);
        A00 = c9z9Arr;
    }

    public C9Z9(String str, int i, int i2) {
        this.mCppValue = i2;
    }

    public static C9Z9 A00(String str, int i) {
        return new C9Z9(str, i, i);
    }

    public static C9Z9 valueOf(String str) {
        return (C9Z9) Enum.valueOf(C9Z9.class, str);
    }

    public static C9Z9[] values() {
        return (C9Z9[]) A00.clone();
    }
}
